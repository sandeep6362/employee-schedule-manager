import java.util.*;

class Employee {
    String name;
    Map<String, String> preferences = new HashMap<>();
    Map<String, String> schedule = new HashMap<>();
    int daysWorked = 0;

    Employee(String name) {
        this.name = name;
    }
}

public class EmployeeScheduler {

    static String[] DAYS = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
    static String[] SHIFTS = {"Morning","Afternoon","Evening"};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        List<Employee> employees = new ArrayList<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n;i++){
            System.out.print("Enter employee name: ");
            String name = sc.nextLine();
            Employee emp = new Employee(name);

            for(String day : DAYS){
                while(true){
                    System.out.print(name + "'s preferred shift on " + day + " (Morning/Afternoon/Evening): ");
                    String pref = sc.nextLine();
                    if(Arrays.asList(SHIFTS).contains(pref)){
                        emp.preferences.put(day, pref);
                        break;
                    } else {
                        System.out.println("Invalid shift. Try again.");
                    }
                }
            }
            employees.add(emp);
        }

        Map<String, Map<String, List<String>>> schedule = new HashMap<>();

        for(String day : DAYS){
            schedule.put(day, new HashMap<>());
            for(String shift : SHIFTS){
                schedule.get(day).put(shift, new ArrayList<>());
            }
        }

        for(String day : DAYS){
            for(Employee emp : employees){
                if(emp.daysWorked >= 5) continue;

                String preferred = emp.preferences.get(day);

                if(schedule.get(day).get(preferred).size() < 2){
                    schedule.get(day).get(preferred).add(emp.name);
                    emp.schedule.put(day, preferred);
                    emp.daysWorked++;
                } else {
                    boolean assigned = false;
                    for(String shift : SHIFTS){
                        if(schedule.get(day).get(shift).size() < 2){
                            schedule.get(day).get(shift).add(emp.name);
                            emp.schedule.put(day, shift);
                            emp.daysWorked++;
                            assigned = true;
                            break;
                        }
                    }
                    if(!assigned) continue;
                }
            }
        }

        for(String day : DAYS){
            for(String shift : SHIFTS){
                while(schedule.get(day).get(shift).size() < 2){
                    List<Employee> available = new ArrayList<>();
                    for(Employee e : employees){
                        if(e.daysWorked < 5 && !e.schedule.containsKey(day)){
                            available.add(e);
                        }
                    }
                    if(available.isEmpty()) break;

                    Employee chosen = available.get(rand.nextInt(available.size()));
                    schedule.get(day).get(shift).add(chosen.name);
                    chosen.schedule.put(day, shift);
                    chosen.daysWorked++;
                }
            }
        }

        System.out.println("\nFINAL WEEKLY SCHEDULE\n");

        for(String day : DAYS){
            System.out.println(day);
            for(String shift : SHIFTS){
                System.out.println("  " + shift + ": " + schedule.get(day).get(shift));
            }
            System.out.println();
        }

        sc.close();
    }
}