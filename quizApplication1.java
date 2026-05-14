package com.gqt.quizApplication;

import java.util.Scanner;

public class quizApplication1 {
	int life_line = 1;
	int reward = 0;
	int f_f = 1;
	int audiencePoll = 1;
	int skip_question = 1;
	int l1 = 1;
	int l2 = 1;
	int l3 = 1;
	String GREEN = "\u001B[32m";
	String RED = "\u001B[31m";
	String RESET = "\u001B[0m";
	String BLUE = "\u001B[34m";

	public void quiz() {

		Scanner s = new Scanner(System.in);
		System.out.println("---------------------");
		long userId = 83175L;
		int pin = 13;
		System.out.println(" LOGIN ACCOUNT ");
		System.out.print("Enter the userId : ");
		long id = s.nextLong();
		System.out.println(" ");
		System.out.print("Enter the pin : ");
		int pass = s.nextInt();
		if (userId == id && pin == pass) {

			System.out.println("1) Capital of India?");
			System.out.println(" a) Dehli \n b)mumbai \n c)Chennai \n D)Kolkata  \n e)lifeline");
			System.out.println("Enter your answer : ");
			char ans1 = s.next().charAt(0);
			boolean q1 = false;
			if (ans1 == 'a' || ans1 == 'A') {
				System.out.println(GREEN + " correct answer! " + RESET);
				reward += 1000;
				System.out.println("reward " + reward);
				q1 = true;
			} else if (ans1 == 'e' || ans1 == 'E') {
				System.out.println("options : 1) Audience poll 2)50-50 3)skip");
				System.out.println("select the options : ");
				char option = s.next().charAt(0);
				if (option == '1') {
					if (l1 == 1) {
						l1 = 0;
						System.out.println(
								"a) Delhi-----> 60% /n b)mumbai----> 20% /n c)chennai---> 15% d)kolkata----> 5%");
						System.out.print("select the options : ");
						char aud_opt = s.next().charAt(0);

						if (aud_opt == 'a' || aud_opt == 'A') {
							System.out.println(GREEN + " congratus correct answer " + RESET);
							reward += 1000;
							System.out.println("reward " + reward);
							System.out.println(BLUE + "lifeline is used " + RESET);
							life_line += 1;
							q1 = true;
						}
					}

				} else if (option == '2') {
					if (l2 == 1) {
						l2 = 0;
						System.out.println("a)delhi  b)mumbai");
						char choose = s.next().charAt(0);
						if (choose == 'a') {
							System.out.println(GREEN + "correct answers " + RESET);
							reward += 1000;
							System.out.println("reward " + reward);
							System.out.println(BLUE + "lifeline is used " + RESET);
							life_line += 1;
						} else {
							System.out.println(RED + "you lost the lifeLine " + RESET);
							life_line += 1;
							q1 = true;
						}
					}
				} else if (option == '3') {
					if (l3 == 1) {
						l3 = 0;
						System.out.println("question skipped");
						q1 = true;

					}
				}

			}
			if (!q1) {
				System.out.println(RED + "your answer is wrong " + RESET);
				q1 = false;
			}

		}
		System.out.println("-------------------");
		System.out.println("2)10 + 3 ?");
		System.out.println("a) 12   b) 34  c) 24  D) 13  e)lifeline");
		System.out.println("Enter your answer : ");
		char ans2 = s.next().charAt(0);
		boolean q2 = false;
		if (ans2 == 'd' || ans2 == 'D') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 2000;
			System.out.println("reward " + reward);
			q2 = true;
		} else if (ans2 == 'e' || ans2 == 'E') {
			System.out.println("options : 1) Audience poll 2)50-50 3)skip");
			System.out.println("select the options : ");
			char option2 = s.next().charAt(0);

			if (option2 == '1') {
				if (l1 == 1) {
					l1 = 0;
					System.out.println("a) 12-----> 20% /n b)34----> 20% /n c)24---> 15% d)13----> 45%");
					System.out.print("select the options : ");
					char aud_opt2 = s.next().charAt(0);

					if (aud_opt2 == 'd' || aud_opt2 == 'D') {
						System.out.println(GREEN + " congratus correct answer " + RESET);
						reward += 2000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
						q2 = true;
					}
				}

			} else if (option2 == '2') {
				if (l2 == 1) {
					l2 = 0;
					System.out.println("a)12  d)13");
					char choose2 = s.next().charAt(0);
					if (choose2 == 'd') {
						System.out.println(GREEN + "correct answers " + RESET);
						reward += 2000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
					} else {
						System.out.println(RED + "you lost the lifeLine " + RESET);
						life_line += 1;
						q2 = true;
					}
				}
			} else if (option2 == '3') {
				if (l3 == 1) {
					l3 = 0;
					System.out.println("question skipped");
					q2 = true;

				}
			}
		} else if (!q2) {
			System.out.println(RED + "your answer is wrong " + RESET);
			q2 = false;
		}

		System.out.println("------------------");
		System.out.println("3)Java developed by?");
		System.out.println("A) James Gosling  B) Dennis  C)Elon  D)Bill e)lifeline");
		System.out.println("Enter your answer : ");
		char ans3 = s.next().charAt(0);
		boolean q3 = false;
		if (ans3 == 'a' || ans3 == 'A') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 3000;
			System.out.println("reward " + reward);
			q3 = true;
		} else if (ans3 == 'e' || ans3 == 'E') {
			System.out.println("options : 1) Audience poll 2)50-50 3)skip");
			System.out.println("select the options : ");
			char option3 = s.next().charAt(0);
			if (option3 == '1') {
				if (l1 == 1) {
					l1 = 0;
					System.out
							.println("a) James Gosling-----> 40%  b)Dennis----> 20% /n c)Elon---> 15% d)Bill----> 25%");
					System.out.print("select the options : ");
					char aud_opt3 = s.next().charAt(0);

					if (aud_opt3 == 'a' || aud_opt3 == 'A') {
						System.out.println(GREEN + " congratus correct answer " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
						q3 = true;
					}
				}
			} else if (option3 == '2') {
				if (l2 == 1) {
					l2 = 0;
					System.out.println("a)James Gosling  b)Dennis");
					char choose3 = s.next().charAt(0);
					if (choose3 == 'a') {
						System.out.println(GREEN + "correct answers " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
					} else {
						System.out.println(RED + "you lost the lifeLine " + RESET);
						life_line += 1;
						q3 = true;
					}
				}
			} else if (option3 == '3') {
				if (l3 == 1) {
					l3 = 0;
					System.out.println("question skipped");
					q3 = true;

				}
			}
		} else if (!q3) {
			System.out.println(RED + "your answer is wrong " + RESET);
			q3 = false;
		}

		System.out.println("--------------");
		System.out.println("4) Which is OOP concept?");
		System.out.println("A. Encapsulation \n B. Loop \n C. Variable  \n D. Array \n E.lifeLine");
		System.out.println("Enter your answer ");
		char ans4 = s.next().charAt(0);
		boolean q4 = false;
		if (ans4 == 'a' || ans4 == 'A') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 3000;
			System.out.println("reward " + reward);
			q4 = true;
		} else if (ans4 == 'e' || ans4 == 'E') {
			System.out.println("options : 1) Audience poll 2)50-50 3)skip");
			System.out.println("select the options : ");
			char option4 = s.next().charAt(0);
			if (option4 == '1') {
				if (l1 == 1) {
					l1 = 0;
					System.out.println(
							"a) Encapsulation -----> 40%  b)Loop----> 20% /n c)variable---> 15% d)Array----> 25%");
					System.out.print("select the options : ");
					char aud_opt4 = s.next().charAt(0);

					if (aud_opt4 == 'a' || aud_opt4 == 'A') {
						System.out.println(GREEN + " congratus correct answer " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
						q4 = true;
					}
				}
			} else if (option4 == '2') {
				if (l2 == 1) {
					l2 = 0;
					System.out.println("a)Encapsulation  b)Loop");
					char choose4 = s.next().charAt(0);
					if (choose4 == 'a') {
						System.out.println(GREEN + "correct answers " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
					} else {
						System.out.println(RED + "you lost the lifeLine " + RESET);
						life_line += 1;
						q4 = true;
					}
				}
			} else if (option4 == '3') {
				if (l3 == 1) {
					l3 = 0;
					System.out.println("question skipped");
					q3 = true;

				}
			}
		} else if (!q4) {
			System.out.println(RED + "your answer is wrong " + RESET);
			q4 = false;
		}

		System.out.println("-------------------");

		System.out.println("5) Size of int?");
		System.out.println("A) 2  B) 4  C) 8  D) 16  E) lifeline F)Exit");
		char ans5 = s.next().charAt(0);
		boolean q5 = false;

		if (ans5 == 'b' || ans5 == 'B') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 5000;
			System.out.println("reward " + reward);
			q5 = true;
		} else if (ans5 == 'e' || ans5 == 'E') {
			System.out.println("options : 1) Audience poll 2)50-50 3)skip");
			System.out.println("select the options : ");
			char option5 = s.next().charAt(0);
			if (option5 == '1') {
				if (l1 == 1) {
					l1 = 0;
					System.out.println("a) 2 -----> 20%  b)4----> 40% /n c)8---> 15% d)16----> 25%");
					System.out.print("select the options : ");
					char aud_opt5 = s.next().charAt(0);

					if (aud_opt5 == 'b' || aud_opt5 == 'B') {
						System.out.println(GREEN + " congratus correct answer " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
						q5 = true;
					}
				}
			} else if (option5 == '2') {
				if (l2 == 1) {
					l2 = 0;
					System.out.println("a)2  b)4");
					char choose5 = s.next().charAt(0);
					if (choose5 == 'b') {
						System.out.println(GREEN + "correct answers " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
					} else {
						System.out.println(RED + "you lost the lifeLine " + RESET);
						life_line += 1;
						q5 = true;
					}
				}
			} else if (option5 == '3') {
				if (l3 == 1) {
					l3 = 0;
					System.out.println("question skipped");
					q5 = true;

				}
			}
		} else if (ans5 == 'f' || ans5 == 'F') {
			System.out.println(RED + "exited with rs." + reward + RESET);
			System.exit(0);
		} else if (!q5) {
			System.out.println(RED + "your answer is wrong " + RESET);
			q5 = false;
		}
		System.out.println("-------------------");

		System.out.println("6) Which keyword for inheritance?");
		System.out.println("A) implement  B) extends  C) inherit  D) super  E) lifeline");
		char ans6 = s.next().charAt(0);
		boolean q6 = false;
		if (ans6 == 'b' || ans6 == 'B') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 6000;
			System.out.println("reward " + reward);
		} else if (ans6 == 'e' || ans6 == 'E') {
			System.out.println("options : 1) Audience poll 2)50-50 3)skip");
			System.out.println("select the options : ");
			char option6 = s.next().charAt(0);
			if (option6 == '1') {
				if (l1 == 1) {
					l1 = 0;
					System.out.println(
							"a) implement -----> 20%  b)extends----> 40% /n c)inherit---> 15% d)super----> 25%");
					System.out.print("select the options : ");
					char aud_opt6 = s.next().charAt(0);

					if (aud_opt6 == 'b' || aud_opt6 == 'B') {
						System.out.println(GREEN + " congratus correct answer " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
						q6 = true;
					}
				}
			} else if (option6 == '2') {
				if (l2 == 1) {
					l2 = 0;
					System.out.println("a)implement  b)extends");
					char choose6 = s.next().charAt(0);
					if (choose6 == 'b') {
						System.out.println(GREEN + "correct answers " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
					} else {
						System.out.println(RED + "you lost the lifeLine " + RESET);
						life_line += 1;
						q6 = true;
					}
				}
			} else if (option6 == '3') {
				if (l3 == 1) {
					l3 = 0;
					System.out.println("question skipped");
					q5 = true;
				}

			}
		} else if (!q6) {
			System.out.println(RED + "your answer is wrong " + RESET);
			q6 = false;
		}
		System.out.println("-------------------");

		System.out.println("7) JVM stands for?");
		System.out.println("A) Java VM  B) Java Virtual Machine  C) JVM Machine  D) None  E) lifeline");
		char ans7 = s.next().charAt(0);
		boolean q7 = false;
		if (ans7 == 'b' || ans7 == 'B') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 7000;
			System.out.println("reward " + reward);
			q7 = true;
		} else if (ans7 == 'e' || ans7 == 'E') {
			System.out.println("options : 1) Audience poll 2)50-50 3)skip");
			System.out.println("select the options : ");
			char option7 = s.next().charAt(0);
			if (option7 == '1') {
				if (l1 == 1) {
					l1 = 0;
					System.out.println(
							"a) java VM -----> 20%  b)Java Virtual Machine----> 40% /n c)JVM Machine---> 15% d)None----> 25%");
					System.out.print("select the options : ");
					char aud_opt7 = s.next().charAt(0);

					if (aud_opt7 == 'b' || aud_opt7 == 'B') {
						System.out.println(GREEN + " congratus correct answer " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
						q7 = true;
					}
				}
			} else if (option7 == '2') {
				if (l2 == 1) {
					l2 = 0;
					System.out.println("a)implement  b)extends");
					char choose7 = s.next().charAt(0);
					if (choose7 == 'b') {
						System.out.println(GREEN + "correct answers " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
					} else {
						System.out.println(RED + "you lost the lifeLine " + RESET);
						life_line += 1;
						q7 = true;
					}
				}
			} else if (option7 == '3') {
				if (l3 == 1) {
					l3 = 0;
					System.out.println("question skipped");
					q5 = true;
				}
			}
		} else if (!q7) {
			System.out.println(RED + "your answer is wrong " + RESET);
			q7 = false;
		}
		System.out.println("-------------------");

		System.out.println("8) Which loop runs at least once?");
		System.out.println("A) for  B) while  C) do-while  D) switch  E) lifeline");
		char ans8 = s.next().charAt(0);
		boolean q8 = false;
		if (ans8 == 'c' || ans8 == 'C') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 8000;
			System.out.println("reward " + reward);
			q8 = true;
		} else if (ans8 == 'e' || ans8 == 'E') {
			System.out.println("options : 1) Audience poll 2)50-50 3)skip");
			System.out.println("select the options : ");
			char option8 = s.next().charAt(0);
			if (option8 == '1') {
				if (l1 == 1) {
					l1 = 0;
					System.out.println("a)for -----> 20%  b)while----> 15% /n c)do-While---> 40% d)Switch----> 25%");
					System.out.print("select the options : ");
					char aud_opt7 = s.next().charAt(0);

					if (aud_opt7 == 'c' || aud_opt7 == 'C') {
						System.out.println(GREEN + " congratus correct answer " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
						q8 = true;
					}
				}
			} else if (option8 == '2') {
				if (l2 == 1) {
					l2 = 0;
					System.out.println("b)wHILE  b)do-While");
					char choose7 = s.next().charAt(0);
					if (choose7 == 'c') {
						System.out.println(GREEN + "correct answers " + RESET);
						reward += 3000;
						System.out.println("reward " + reward);
						System.out.println(BLUE + "lifeline is used " + RESET);
						life_line += 1;
					} else {
						System.out.println(RED + "you lost the lifeLine " + RESET);
						life_line += 1;
					}
				}
			} else if (option8 == '3') {
				if (l3 == 1) {
					l3 = 0;
					System.out.println("question skiped");
				}
			}
		} else if (!q8) {
			System.out.println(RED + "your answer is wrong " + RESET);
			q8 = false;
		}
		System.out.println("-------------------");

		System.out.println("9) Entry point of Java?");
		System.out.println("A) main()  B) start()  C) run()  D) init()");
		char ans9 = s.next().charAt(0);

		if (ans9 == 'a' || ans9 == 'A') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 9000;
			System.out.println("reward " + reward);
		} else {
			System.out.println(RED + "wrong answer " + RESET);
			System.exit(0);
		}

		System.out.println("-------------------");

		System.out.println("10) Which is not primitive?");
		System.out.println("A) int  B) float  C) String  D) char");
		char ans10 = s.next().charAt(0);

		if (ans10 == 'c' || ans10 == 'C') {
			System.out.println(GREEN + " correct answer! " + RESET);
			reward += 10000;
			System.out.println("reward " + reward);
		} else {
			System.out.println(RED + "wrong answer " + RESET);
			System.exit(0);
		}

		System.out.println("-------------------");
		System.out.println(GREEN + " Congratulations! Total Reward: " + reward + RESET);

		if (userId != id) {
			System.out.println(RED + "you entered wrong user id!" + RESET);
		} else if (pin != pass) {
			System.out.println(RED + "please check the pin!" + RESET);
		} else {
			System.out.println(RED + "you entered wrong details " + RESET);
		}
		s.close();
	}

	public static void main(String[] args) {
		quizApplication1 qa = new quizApplication1();
		qa.quiz();

	}

}
