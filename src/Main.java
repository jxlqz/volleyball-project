
import java.util.*;

public class Main {
    private static final int WINNING_POINTS = 25;
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        PlayerPool pool = new PlayerPool();

        draftPlayers(pool, input);
    }

    public static int roll(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }

    public static int readChoice(Scanner input, int min, int max) {
        while (true) {
            String line = input.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= min && choice <= max) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }
            System.out.println("Choose a number from " + min + " to " + max + ".");
        }
    }

    public static void draftPlayers(PlayerPool pool, Scanner input) {

        System.out.println("CHOOSE YOUR MAIN SETTER");
        Player mainSetter = Draft.choosePlayer(pool.getSetters(), input);

        System.out.println();

        System.out.println("CHOOSE YOUR SUBSTITUTE SETTER");
        Player subSetter = Draft.choosePlayer(pool.getSetters(), input);

        System.out.println();

        System.out.println("Great choices! Your main setter: " + mainSetter);
        System.out.println("Your substitute setter: " + subSetter);

        System.out.println();

        System.out.println("CHOOSE YOUR MAIN LIBERO");
        Player mainLibero = Draft.choosePlayer(pool.getLiberos(), input);

        System.out.println();

        System.out.println("CHOOSE YOUR SUBSTITUTE LIBERO");
        Player subLibero = Draft.choosePlayer(pool.getLiberos(), input);

        System.out.println();

        System.out.println("Great choices! Your main libero: " + mainLibero);
        System.out.println("Your substitute libero: " + subLibero);

        System.out.println();

        System.out.println("CHOOSE YOUR FIRST MAIN OUTSIDE");
        Player mainOutside1 = Draft.choosePlayer(pool.getOutsides(), input);

        System.out.println();

        System.out.println("CHOOSE YOUR SECOND MAIN OUTSIDE");
        Player mainOutside2 = Draft.choosePlayer(pool.getOutsides(), input);

        System.out.println();

        System.out.println("CHOOSE YOUR FIRST SUBSTITUTE OUTSIDE");
        Player subOutside1 = Draft.choosePlayer(pool.getOutsides(), input);

        System.out.println();

        System.out.println("CHOOSE YOUR SECOND SUBSTITUTE OUTSIDE");
        Player subOutside2 = Draft.choosePlayer(pool.getOutsides(), input);

        System.out.println();

        System.out.println("Great choices! Your main outsides: "
                + mainOutside1 + " and " + mainOutside2);

        System.out.println("Your substitute outsides: "
                + subOutside1 + " and " + subOutside2);

        Team team = new Team(
                mainSetter,
                subSetter,
                mainLibero,
                subLibero,
                mainOutside1,
                mainOutside2,
                subOutside1,
                subOutside2
        );

        System.out.println("\nYOUR TEAM");
        team.displayTeam();

        team.choosePlaystyle(input);
        team.displayTeamStats();

        int cpuPlaystyle;

        if (team.getAverageAttack() > team.getAverageReceive()) {
            cpuPlaystyle = 2;
        } else if (team.getAverageReceive() > team.getAverageAttack()) {
            cpuPlaystyle = 1;
        } else {
            cpuPlaystyle = 3;
        }

        Player cpuMainSetter =
                Draft.chooseBestSettingPlayer(pool.getSetters());

        Player cpuSubSetter =
                Draft.chooseBestSettingPlayer(pool.getSetters());

        Player cpuMainLibero =
                Draft.chooseBestReceivePlayer(pool.getLiberos());

        Player cpuSubLibero =
                Draft.chooseBestReceivePlayer(pool.getLiberos());

        Player cpuMainOutside1;
        Player cpuMainOutside2;

        if (cpuPlaystyle == 1) {

            cpuMainOutside1 =
                    Draft.chooseBestAttackPlayer(pool.getOutsides());

            cpuMainOutside2 =
                    Draft.chooseBestAttackPlayer(pool.getOutsides());

        } else if (cpuPlaystyle == 2) {

            cpuMainOutside1 =
                    Draft.chooseBestReceivePlayer(pool.getOutsides());

            cpuMainOutside2 =
                    Draft.chooseBestReceivePlayer(pool.getOutsides());

        } else {

            cpuMainOutside1 =
                    Draft.chooseBestAttackPlayer(pool.getOutsides());

            cpuMainOutside2 =
                    Draft.chooseBestReceivePlayer(pool.getOutsides());
        }

        Player cpuSubOutside1 = pool.getOutsides().remove(0);
        Player cpuSubOutside2 = pool.getOutsides().remove(0);

        Team cpuTeam = new Team(
                cpuMainSetter,
                cpuSubSetter,
                cpuMainLibero,
                cpuSubLibero,
                cpuMainOutside1,
                cpuMainOutside2,
                cpuSubOutside1,
                cpuSubOutside2
        );

        cpuTeam.setPlaystyle(cpuPlaystyle);

        System.out.println("\nCPU TEAM");
        cpuTeam.displayTeam();

        System.out.println("\nCPU TEAM STATS");
        cpuTeam.displayTeamStats();

        int userPoints = 0;
        int cpuPoints = 0;




        while (Math.max(userPoints, cpuPoints) < WINNING_POINTS || Math.abs(userPoints - cpuPoints) < 2) {

            boolean rallyOver = false;
            System.out.println("\nCPU SERVES");

            System.out.println("What serve are you preparing for?");
            System.out.println("1. Jumpserve");
            System.out.println("2. Float serve");
            int preparation = readChoice(input, 1, 2);

            int target = (int) (Math.random() * 100);

            Player receiver;

            if (target < 40) {
                receiver = team.getMainLibero();
            } else if (target < 67) {
                receiver = team.getMainOutside1();
            } else if (target < 94) {
                receiver = team.getMainOutside2();
            } else {
                receiver = team.getMainSetter();
            }
            int serveType = (int) (Math.random() * 4);

            String serve;

            int serveCategory;
            if (serveType == 0) {
                serve = "Jump Serve";
                serveCategory = 1;
            } else if (serveType == 1) {
                serve = "Float Serve";
                serveCategory = 2;
            } else if (serveType == 2) {
                serve = "Jump Float";
                serveCategory = 2;
            } else {
                serve = "Hybrid Serve";
                serveCategory = (int) (Math.random() * 2) + 1;
            }
            System.out.println("CPU used a " + serve + "!");

            boolean preparedCorrectly = preparation == serveCategory;

            if (preparedCorrectly) {
                System.out.println("Good job! You read the serve right.");

            } else {
                System.out.println("You prepared for the wrong serve!");
            }
            System.out.println("The serve goes to " + receiver.getName() + "!");

            int receiveScore = receiver.getReceive();

            if (preparedCorrectly) {
                receiveScore += 10;
            } else {
                receiveScore -= 10;
            }

            receiveScore += (int) (Math.random() * 41) - 20;
            int passQuality;

            if (receiveScore >= 90) {
                System.out.println("PERFECT PASS! 3/3");
                passQuality = 3;
            } else if (receiveScore >= 75) {
                System.out.println("GOOD PASS! 2/3");
                passQuality = 2;
            } else if (receiveScore >= 60) {
                System.out.println("BAD PASS! 1/3");
                passQuality = 1;
            } else if (receiveScore >= 40) {
                System.out.println("SHANK!");
                passQuality = 0;
            } else {
                System.out.println("ACE!");

                passQuality = -1;
            }

            if (passQuality == -1) {
                System.out.println("CPU wins the point!");
                cpuPoints++;
                rallyOver = true;
            }

            if (passQuality == 0) {
                System.out.println("The pass is shanked!");

                int saveChance = (int) (Math.random() * 100);

                if (saveChance < 60) {
                    System.out.println("Your team manages to save the ball!");
                    passQuality = 1;
                } else {
                    System.out.println("Nobody saved it! CPU wins the point.");
                    cpuPoints++;
                    rallyOver = true;
                }
            }
            if (!rallyOver) {
                while (true) {
                    System.out.println("\nWHO DO YOU WANT TO SET?");
                    System.out.println("1. " + team.getMainOutside1().getName());
                    System.out.println("2. " + team.getMainOutside2().getName());
                    int hitterChoice = readChoice(input, 1, 2);
                    Player hitter = hitterChoice == 1 ? team.getMainOutside1() : team.getMainOutside2();

                    System.out.println(team.getMainSetter().getName() + " sets " + hitter.getName() + "!");
                    int settingScore = team.getMainSetter().getSetting();
                    if (passQuality == 3) {
                        settingScore += 15;
                    } else if (passQuality == 2) {
                        settingScore += 5;
                    } else {
                        settingScore -= 15;
                    }
                    settingScore += roll(-10, 10);
                    int setQuality;
                    if (settingScore >= 90) {
                        System.out.println("PERFECT SET!");
                        setQuality = 3;
                    } else if (settingScore >= 75) {
                        System.out.println("GOOD SET!");
                        setQuality = 2;
                    } else if (settingScore >= 55) {
                        System.out.println("BAD SET!");
                        setQuality = 1;
                    } else {
                        System.out.println("SETTING ERROR! CPU wins the point.");
                        cpuPoints++;
                        rallyOver = true;
                        break;
                    }

                    System.out.println("\nCHOOSE YOUR ATTACK!");
                    System.out.println("1. Power cross");
                    System.out.println("2. Power line");
                    System.out.println("3. Sharp cut shot");
                    System.out.println("4. Roll shot");
                    System.out.println("5. Tip");
                    System.out.println("6. Tool the block");
                    System.out.println("7. Hit the seam");
                    System.out.println("8. Off-speed spike");
                    int attackChoice = readChoice(input, 1, 8);
                    String[] attackNames = {"Power cross", "Power line", "Sharp cut shot", "Roll shot", "Tip", "Tool the block", "Hit the seam", "Off-speed spike"};
                    int attackScore = hitter.getAttack();
                    if (setQuality == 3) {
                        attackScore += 15;
                    } else if (setQuality == 2) {
                        attackScore += 5;
                    } else {
                        attackScore -= 15;
                    }
                    int digDifficulty;
                    int blockRisk;
                    int targetZone;
                    if (attackChoice == 1) {
                        attackScore -= 10;
                        digDifficulty = 25;
                        blockRisk = 20;
                        targetZone = 1;
                    } else if (attackChoice == 2) {
                        attackScore -= 15;
                        digDifficulty = 28;
                        blockRisk = 20;
                        targetZone = 2;
                    } else if (attackChoice == 3) {
                        attackScore -= 20;
                        digDifficulty = 30;
                        blockRisk = 10;
                        targetZone = 1;
                    } else if (attackChoice == 4) {
                        attackScore += 8;
                        digDifficulty = 8;
                        blockRisk = 5;
                        targetZone = 3;
                    } else if (attackChoice == 5) {
                        attackScore += 12;
                        digDifficulty = 0;
                        blockRisk = 0;
                        targetZone = 4;
                    } else if (attackChoice == 6) {
                        attackScore -= 15;
                        digDifficulty = 5;
                        blockRisk = 0;
                        targetZone = 2;
                    } else if (attackChoice == 7) {
                        attackScore -= 12;
                        digDifficulty = 23;
                        blockRisk = 15;
                        targetZone = 5;
                    } else {
                        attackScore += 3;
                        digDifficulty = 12;
                        blockRisk = 8;
                        targetZone = 3;
                    }
                    System.out.println(hitter.getName() + " uses " + attackNames[attackChoice - 1] + "!");
                    attackScore = Math.max(5, Math.min(95, attackScore + roll(-10, 10)));
                    if (roll(0, 99) >= attackScore) {
                        System.out.println("ATTACK ERROR! CPU wins the point.");
                        cpuPoints++;
                        rallyOver = true;
                        break;
                    }

                    boolean cpuBlockUp = Math.random() < 0.55;
                    if (cpuBlockUp) {
                        System.out.println("CPU tries to block!");
                        if (attackChoice == 6) {
                            int toolChance = 30 + hitter.getAttack() / 3;
                            if (setQuality == 3) {
                                toolChance += 10;
                            }
                            if (roll(0, 99) < toolChance) {
                                System.out.println("TOOL! Your team wins the point!");
                                userPoints++;
                                rallyOver = true;
                                break;
                            }
                            digDifficulty = 0;
                            System.out.println("The CPU keeps the tool attempt in play!");
                        } else if (roll(0, 99) < blockRisk) {
                            System.out.println("STUFF BLOCK! CPU wins the point.");
                            cpuPoints++;
                            rallyOver = true;
                            break;
                        } else if (attackChoice == 6) {
                            digDifficulty = 0;
                            System.out.println("No block to tool!");
                        }
                    }

                    int cpuDigScore = cpuTeam.getMainLibero().getReceive();

                    cpuDigScore -= digDifficulty;
                    cpuDigScore += roll(-20, 20);

                    if (cpuDigScore < 50) {
                        System.out.println("KILL! Your team wins the point.");
                        userPoints++;
                        rallyOver = true;
                        break;
                    } else if (cpuDigScore < 70) {
                        System.out.println("CPU makes a bad dig!");
                    } else if (cpuDigScore < 85) {
                        System.out.println("CPU makes a good dig!");
                    } else {
                        System.out.println("CPU makes a perfect dig!");
                    }

                    System.out.println("\nCPU prepares to counterattack!");


                    if (cpuDigScore >= 70 && roll(0, 99) < 15) {

                        System.out.println("CPU SETTER DUMP!");

                        int dumpScore = cpuTeam.getMainSetter().getSetting()
                                - team.getMainLibero().getReceive() / 2
                                + roll(-10, 10);

                        if (roll(0, 99) < Math.max(10, Math.min(70, dumpScore))) {

                            System.out.println("The setter catches your defense off guard!");
                            System.out.println("CPU wins the point!");

                            cpuPoints++;
                            rallyOver = true;
                            break;
                        }

                        System.out.println("YOUR LIBERO SAVES THE DUMP!");

                        passQuality = 2;

                        continue;
                    }


                    Player cpuHitter;

                    if (roll(0, 1) == 0) {

                        cpuHitter = cpuTeam.getMainOutside1();

                    } else {

                        cpuHitter = cpuTeam.getMainOutside2();
                    }

                    System.out.println(cpuTeam.getMainSetter().getName()
                            + " sets " + cpuHitter.getName() + "!");

                    int cpuSettingScore = cpuTeam.getMainSetter().getSetting();

                    if (cpuDigScore >= 85) {

                        cpuSettingScore += 10;

                    } else if (cpuDigScore < 70) {

                        cpuSettingScore -= 15;
                    }

                    cpuSettingScore += roll(-10, 10);

                    if (cpuSettingScore < 55) {

                        System.out.println("CPU SETTING ERROR!");
                        System.out.println("Your team wins the point!");

                        userPoints++;
                        rallyOver = true;
                        break;
                    }

                    int cpuAttackScore = cpuHitter.getAttack();

                    if (cpuSettingScore >= 90) {

                        System.out.println("CPU makes a perfect set!");

                        cpuAttackScore += 15;

                    } else if (cpuSettingScore >= 75) {

                        System.out.println("CPU makes a good set!");

                        cpuAttackScore += 5;

                    } else {

                        System.out.println("CPU makes a bad set!");

                        cpuAttackScore -= 15;
                    }

                    cpuAttackScore += roll(-15, 10);

                    cpuAttackScore = Math.max(5, Math.min(95, cpuAttackScore));

                    if (roll(0, 99) >= cpuAttackScore) {

                        System.out.println("CPU ATTACK ERROR!");
                        System.out.println("Your team wins the point!");

                        userPoints++;
                        rallyOver = true;
                        break;
                    }

                    int cpuTargetZone = roll(1, 3);

                    System.out.println("\nWHERE DO YOU EXPECT THE CPU TO ATTACK?");

                    System.out.println("1. Cross court");
                    System.out.println("2. Line");
                    System.out.println("3. Short court");

                    int defenseChoice = readChoice(input, 1, 3);

                    Player defender;

                    if (cpuTargetZone == 1) {

                        defender = team.getMainOutside1();

                        System.out.println("CPU hits cross court!");

                    } else if (cpuTargetZone == 2) {

                        defender = team.getMainOutside2();

                        System.out.println("CPU hits down the line!");

                    } else {

                        defender = team.getMainLibero();

                        System.out.println("CPU tips the ball!");
                    }

                    int defenseScore = defender.getReceive();

                    if (defenseChoice == cpuTargetZone) {

                        defenseScore += 15;

                        System.out.println("You read the attack correctly!");

                    } else {

                        defenseScore -= 10;

                        System.out.println("Your defense is out of position!");
                    }

                    defenseScore += roll(-20, 20);

                    defenseScore = Math.max(5, Math.min(95, defenseScore));

                    if (roll(0, 99) >= defenseScore) {

                        System.out.println("CPU KILL!");
                        System.out.println("CPU wins the point!");

                        cpuPoints++;
                        rallyOver = true;
                        break;
                    }

                    System.out.println(defender.getName() + " digs the ball!");

                    if (defenseScore >= 90) {

                        System.out.println("PERFECT DIG!");

                        passQuality = 3;

                    } else if (defenseScore >= 70) {

                        System.out.println("GOOD DIG!");

                        passQuality = 2;

                    } else {

                        System.out.println("BAD DIG!");

                        passQuality = 1;
                    }

                    System.out.println("YOUR TEAM COUNTERATTACKS!");


                }

        }
            System.out.println("\nSCORE: " + userPoints + " — " + cpuPoints);


        }

        System.out.println("\nFINAL SCORE: " + userPoints + " — " + cpuPoints);

        if (userPoints > cpuPoints) {
            System.out.println("Your team wins!");
        } else {
            System.out.println("CPU wins!");
        }
    }
}

