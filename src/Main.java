//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }
    int age = 17;
    if (age >= 18) {
        System.out.println("peopleIs18YearOldOrOlder");
    } else {
        System.out.println("hasntReachedTheAgeOfMajoritySoWeNeedToWait");
    }

    int temperature = 0;
    if (temperature < 5 || temperature > 5) {
        System.out.println("needPutOnHat");

    }
    int speed = 50;
    if (speed <= 60) {
        System.out.println("youWillHaveToPayFine");
    } else {
        System.out.println("youCanDriveCalmly");
    }


    int age1 = 5;
    if (age1 > 2 && age1 < 6) {
        System.out.println("needGoKindergarten");
    } else {
        System.out.println("noNeedGoKindergarten");
    }
    int age2 = 10;
    if (age2 > 7 && age2 < 17) {
        System.out.println("needGoSchool");
    } else {
        System.out.println("noNeedGoSchool");
    }
    int age3 = 33;
    if (age3 >= 18 && age3 <= 24 || age3 < 24) {
        System.out.println("needGoUniversity");
    } else {
        System.out.println("goWork");
    }

    int age4 = 16;
    if (age4 < 5) {
        System.out.println("childAge " + age + ", canRide");
    } else if (age4 >= 5 && age4 <= 14) {
        System.out.print("accompanyingYesNo");
    } else {
        System.out.println("childAge " + age + "cantRide");
        System.out.println("childAge" + age + "canRideWithoutAnAdultAccompanying ");
    }

    int totalCapacity = 102;
    int sittingSeats = 60;
    int standingPlaces = (totalCapacity - sittingSeats);
    int occupiedSeats = 0;
    if (occupiedSeats < totalCapacity) {
        if (occupiedSeats < sittingSeats)
            System.out.println("thereFreeSeatAvailable");
    } else {
        System.out.println("thereAvailableAtandingApace");
        System.out.println("wagonCompletelyPacked");
    }
    int one = 1;
    int two = 2;
    int three = 3;
    if (one > two) {
        if (two > three) {
            System.out.println("largestNumber" + one);
        } else System.out.println("largestNumber" + two);

    } else {
        if (three > two) {
            System.out.println("largestNumber" + three);
        } else {
            System.out.println("largestNumber" + two);


        }
    }
}
















