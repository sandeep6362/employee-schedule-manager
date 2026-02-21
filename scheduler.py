import random

DAYS = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"]
SHIFTS = ["Morning", "Afternoon", "Evening"]

class Employee:
    def __init__(self, name):
        self.name = name
        self.preferences = {}
        self.schedule = {}
        self.days_worked = 0

employees = []

n = int(input("Enter number of employees: "))

for i in range(n):
    name = input("Enter employee name: ")
    emp = Employee(name)
    for day in DAYS:
        while True:
            pref = input(f"{name}'s preferred shift on {day} (Morning/Afternoon/Evening): ")
            if pref in SHIFTS:
                emp.preferences[day] = pref
                break
            else:
                print("Invalid shift. Try again.")
    employees.append(emp)

schedule = {day: {shift: [] for shift in SHIFTS} for day in DAYS}

for day in DAYS:
    for emp in employees:
        if emp.days_worked >= 5:
            continue
        preferred = emp.preferences[day]
        if len(schedule[day][preferred]) < 2:
            schedule[day][preferred].append(emp.name)
            emp.schedule[day] = preferred
            emp.days_worked += 1
        else:
            assigned = False
            for shift in SHIFTS:
                if len(schedule[day][shift]) < 2:
                    schedule[day][shift].append(emp.name)
                    emp.schedule[day] = shift
                    emp.days_worked += 1
                    assigned = True
                    break
            if not assigned:
                continue

for day in DAYS:
    for shift in SHIFTS:
        while len(schedule[day][shift]) < 2:
            available = [
                e for e in employees
                if e.days_worked < 5 and day not in e.schedule
            ]
            if not available:
                break
            chosen = random.choice(available)
            schedule[day][shift].append(chosen.name)
            chosen.schedule[day] = shift
            chosen.days_worked += 1

print("\nFINAL WEEKLY SCHEDULE\n")

for day in DAYS:
    print(day)
    for shift in SHIFTS:
        print(f"  {shift}: {', '.join(schedule[day][shift])}")
    print()