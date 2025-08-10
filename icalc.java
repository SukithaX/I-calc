import java.util.*;
class icalc{
	public static void main(String args[]){
		Scanner input = new Scanner(System.in);

		while(true) {
		System.out.print("\033[H\033[2J");
		System.out.flush();

		System.out.println("                                           __   ______             __                                                                ");
		System.out.println("                                          |  \\ /      \\           |  \\                                                            ");
		System.out.println("                                           \\$$|  $$$$$$\\  ______  | $$   ______                                                    ");
		System.out.println("                                          |  \\| $$   \\$$ |      \\ | $$ /       \\                                                 ");
		System.out.println("                                          | $$| $$        \\$$$$$$\\| $$|  $$$$$$$                                                   ");
		System.out.println("                                          | $$| $$   __  /      $$| $$| $$                                                           ");
		System.out.println("                                          | $$| $$__/  \\   $$$$$$$| $$| $$_____                                                     ");
		System.out.println("                                          | $$ \\      $$ \\$$    $$| $$ \\$$     \\                                                 ");
		System.out.println("                                           \\$$  \\$$$$$$  \\$$$$$$$ \\$$  \\$$$$$$$                                                 ");
				  
		System.out.println();
		System.out.println(" _   _                         _                          _____                                           _");
		System.out.println("| \\ | |                       | |                       / _____|                                         | |");
		System.out.println("|  \\| |  __   __   _ __ ___   | |__      ___    _ __   | |         ___    _ __   __    __   ___   _ __   | |_    ___    _ __");
		System.out.println("| . ` | |  | |  | | '_  `_ \\  | '_ \\   /  _ \\  | *__|  | |        / _ \\  | '_ \\  \\ \\  / /  / _ \\ | '__|  | __|  / _ \\  | '__|");
		System.out.println("| |\\  | |  |_|  | | | | | | | | | ) | |  __ /  | |     | |_____  | (_) | | | | |  \\ \\/ /  |  __/ | |     | |_  |  __/  | |");
		System.out.println("|_| \\_|  \\__,___| |_| |_| |_| |_.__/   \\____|  |_|      \\______|  \\___/  |_| |_|   \\__/    \\___| |_|      \\__|  \\___|  |_|");
		System.out.println();
		System.out.println("====================================================================================================================================");
		System.out.println();
		System.out.println();

			System.out.println();
			System.out.println("[01] Decimal Converter");
			System.out.println();
			System.out.println("[02] Binary Converter");
			System.out.println();
			System.out.println("[03] Octal Converter");
			System.out.println();
			System.out.println("[04] Hexadecimal Converter");
			System.out.println();
			System.out.println("[05] Roman Number Converter");
			System.out.println();
			System.out.println("---------------------------------");
			System.out.println();
			System.out.print("Enter an Option to Continue > ");
			int num=input.nextInt();
			System.out.println();

			if(num==1) {
				while(true) {
					System.out.print("\033[H\033[2J");
					System.out.flush();

					System.out.println("+------------------------------------+");
					System.out.println("|           Decimal Converter        |");
					System.out.println("+------------------------------------+");
					
					System.out.print("Enter a Decimal number: ");
					String decinum=input.next();

					boolean isValid=true;
					for(int i=0;i<decinum.length();i++) {
						if(decinum.charAt(i)<'0'||decinum.charAt(i)>'9') {
							isValid=false;
							break;
						}
					}

					if(!isValid) {
						System.out.println("Wrong input...");
						continue;
					}

					int deci=0;
					for(int i=0;i<decinum.length();i++) {
						deci=deci*10+(decinum.charAt(i)-'0');
					}
					int tempnum;

					if(deci==0) {
						System.out.println("Binary number: 0");
					} else {
						tempnum=deci;
						int[] binry=new int[32];
						int binryIndex=0;
						for(;tempnum>0;tempnum/=2) {
							binry[binryIndex++]=tempnum%2;
						}
						System.out.print("Binary number: ");
						for(int i=binryIndex-1;i>=0;i--) {
							System.out.print(binry[i]);
						}
						System.out.println();
					}

					if(deci==0) {
						System.out.println("Octal number: 0");
					} else {
						tempnum=deci;
						int[] octl=new int[32];
						int octaIndex=0;
						for(;tempnum>0;tempnum/=8) {
							octl[octaIndex++]=tempnum%8;
						}
						System.out.print("Octal number: ");
						for(int i=octaIndex-1;i>=0;i--) {
							System.out.print(octl[i]);
						}
						System.out.println();
					}
					
					if(deci==0) {
						System.out.println("Hexadecimal number: 0");
					} else {
						tempnum=deci;
						char[] hexa=new char[32];
						int hexaIndex=0;
						for(;tempnum>0;tempnum/=16) {
							int remainder=tempnum%16;
							hexa[hexaIndex++]=(remainder<10)?(char)('0'+remainder):(char)('A'+remainder-10);
						}
						System.out.print("Hexadecimal number: ");
						for(int i=hexaIndex-1;i>=0;i--) {
							System.out.print(hexa[i]);
						}
						System.out.println();
					}

					System.out.print("Do you want to go to homepage (Y/N) -> ");
					char homeChoice=input.next().toUpperCase().charAt(0);
					if(homeChoice=='Y') {
						break;
					} else {
						System.out.println("Program is End");
						System.exit(0);
					}
				}
			} else if(num==2){
				while(true) {
					System.out.print("\033[H\033[2J");
					System.out.flush();

					System.out.println("+------------------------------------+");
					System.out.println("|           Binary Converter         |");
					System.out.println("+------------------------------------+");

					System.out.print("Enter a Binary number: ");
					String bininum=input.next();

					boolean isValid=true;
					for(int i=0;i<bininum.length();i++) {
						if(bininum.charAt(i)!='0' && bininum.charAt(i)!='1') {
							isValid=false;
							break;
						}
					}

					if(!isValid) {
						System.out.println("Invalid input...");
						System.out.print("Do you want to input number again (Y/N) -> ");
						char choice=input.next().toUpperCase().charAt(0);
						if(choice=='Y') {
							continue;
						} else {
							break;
						}
					}

					int deci=0;
					for(int i=0;i<bininum.length();i++) {
						deci=deci*2+(bininum.charAt(i)-'0');
					}
					System.out.println("Decimal number: "+deci);

					if(deci==0) {
						System.out.println("Octal number: 0");
					} else {
						int tempnum=deci;
						int[] octl=new int[32];
						int octaIndex=0;
						for(;tempnum>0;tempnum/=8) {
							octl[octaIndex++]=tempnum%8;
						}
						System.out.print("Octal number: ");
						for(int i=octaIndex-1;i>=0;i--) {
							System.out.print(octl[i]);
						}
						System.out.println();
					}

					if(deci==0) {
						System.out.println("Hexadecimal number: 0");
					} else {
						int tempnum=deci;
						char[] hexa=new char[32];
						int hexaIndex=0;
						for(;tempnum>0;tempnum/=16) {
							int remainder=tempnum%16;
							hexa[hexaIndex++]=(remainder<10)?(char)('0'+remainder):(char)('A'+remainder-10);
						}
						System.out.print("Hexadecimal number: ");
						for(int i=hexaIndex-1;i>=0;i--) {
							System.out.print(hexa[i]);
						}
						System.out.println();
					}

					System.out.print("Do you want to go to homepage (Y/N) -> ");
					char homeChoice=input.next().toUpperCase().charAt(0);
					if(homeChoice=='Y') {
						break;
					} else {
						System.out.println("Program is End");
						System.exit(0);
					}
				}
			
			} else if(num==3){ 
			
				 while(true) {
					System.out.print("\033[H\033[2J");
					System.out.flush();

					System.out.println("+------------------------------------+");
					System.out.println("|           Octal Converter          |");
					System.out.println("+------------------------------------+");

					System.out.print("Enter an Octal number: ");
					String octnum=input.next();

					boolean isValid=true;
					for(int i=0;i<octnum.length();i++) {
						if(octnum.charAt(i)<'0' || octnum.charAt(i)>'7') {
							isValid=false;
							break;
						}
					}

					if(!isValid) {
						System.out.println("Invalid input...");
						System.out.print("Do you want to input number again (Y/N) -> ");
						char choice=input.next().toUpperCase().charAt(0);
						if(choice=='Y') {
							continue;
						} else {
							break;
						}
					}

					int deci=0;
					for(int i=0;i<octnum.length();i++) {
						deci=deci*8+(octnum.charAt(i)-'0');
					}
					System.out.println("Decimal number: "+deci);

					// Binary
					if(deci==0) {
						System.out.println("Binary number: 0");
					} else {
						int tempnum=deci;
						int[] binry=new int[32];
						int binryIndex=0;
						for(;tempnum>0;tempnum/=2) {
							binry[binryIndex++]=tempnum%2;
						}
						System.out.print("Binary number: ");
						for(int i=binryIndex-1;i>=0;i--) {
							System.out.print(binry[i]);
						}
						System.out.println();
					}

					if(deci==0) {
						System.out.println("Hexadecimal number: 0");
					} else {
						int tempnum=deci;
						char[] hexa=new char[32];
						int hexaIndex=0;
						for(;tempnum>0;tempnum/=16) {
							int remainder=tempnum%16;
							hexa[hexaIndex++]=(remainder<10)?(char)('0'+remainder):(char)('A'+remainder-10);
						}
						System.out.print("Hexadecimal number: ");
						for(int i=hexaIndex-1;i>=0;i--) {
							System.out.print(hexa[i]);
						}
						System.out.println();
					}

					System.out.print("Do you want to go to homepage (Y/N) -> ");
					char homeChoice=input.next().toUpperCase().charAt(0);
					if(homeChoice=='Y') {
						break;
					} else {
						System.out.println("Program is End");
						System.exit(0);
					}
				}
			
			
			}else if(num==4){
			
					while(true) {
						System.out.print("\033[H\033[2J");
						System.out.flush();

						System.out.println("+---------------------------------------+");
						System.out.println("|          Hexadecimal Converter        |");
						System.out.println("+---------------------------------------+");

						System.out.print("Enter a Hexadecimal number: ");
						String hexnum=input.next().toUpperCase();

						boolean isValid=true;
						for(int i=0;i<hexnum.length();i++) {
							char ch=hexnum.charAt(i);
							if(!((ch>='0' && ch<='9') || (ch>='A' && ch<='F'))) {
								isValid=false;
								break;
							}
						}

						if(!isValid) {
							System.out.println("Invalid input...");
							System.out.print("Do you want to input number again (Y/N) -> ");
							char choice=input.next().toUpperCase().charAt(0);
							if(choice=='Y') {
								continue;
							} else {
								break;
							}
						}

						int deci=0;
						for(int i=0;i<hexnum.length();i++) {
							char ch=hexnum.charAt(i);
							int value;
							if(ch>='0' && ch<='9') {
								value=ch-'0';
							} else {
								value=ch-'A'+10;
							}
							deci=deci*16+value;
						}
						System.out.println("Decimal number: "+deci);

						if(deci==0) {
							System.out.println("Binary number: 0");
						} else {
							int tempnum=deci;
							int[] binry=new int[32];
							int binryIndex=0;
							for(;tempnum>0;tempnum/=2) {
								binry[binryIndex++]=tempnum%2;
							}
							System.out.print("Binary number: ");
							for(int i=binryIndex-1;i>=0;i--) {
								System.out.print(binry[i]);
							}
							System.out.println();
						}

						if(deci==0) {
							System.out.println("Octal number: 0");
						} else {
							int tempnum=deci;
							int[] octal=new int[32];
							int octalIndex=0;
							for(;tempnum>0;tempnum/=8) {
								octal[octalIndex++]=tempnum%8;
							}
							System.out.print("Octal number: ");
							for(int i=octalIndex-1;i>=0;i--) {
								System.out.print(octal[i]);
							}
							System.out.println();
						}

						System.out.print("Do you want to go to homepage (Y/N) -> ");
						char homeChoice=input.next().toUpperCase().charAt(0);
						if(homeChoice=='Y') {
							break;
						} else {
							System.out.println("Program is End");
							System.exit(0);
						}
					}
					
			} else if(num==5 || num==05) {
					
								while(true) {
					System.out.print("\033[H\033[2J");
					System.out.flush();

					System.out.println("+------------------------------------+");
					System.out.println("|       Roman Number Converter       |");
					System.out.println("+------------------------------------+");
					System.out.println();
					System.out.println();
					System.out.println("1. Decimal to Roman");
					System.out.println();
					System.out.println("2. Roman to Decimal");
					System.out.println();
					System.out.print("Enter your option: ");

					if (!input.hasNextInt()) {
						System.out.println("Invalid input! Only numbers allowed.");
						input.nextLine();
						System.out.print("Do you want to input again? (Y/N): ");
						char again = input.nextLine().toUpperCase().charAt(0);
						if(again != 'Y') break;
						else continue;
					}

					int op = input.nextInt();
					input.nextLine();

					if(op == 1) {
						while(true) {
							System.out.print("\033[H\033[2J");
							System.out.flush();

							System.out.println("+------------------------------------+");
							System.out.println("|     Decimal to Roman Converter     |");
							System.out.println("+------------------------------------+");
							System.out.print("Enter decimal number: ");
							String decStr = input.nextLine();

							boolean validDec = true;
							for(int i=0; i<decStr.length(); i++) {
								if(!(decStr.charAt(i)>='0' && decStr.charAt(i)<='9')) {
									validDec = false;
									break;
								}
							}

							if(!validDec) {
								System.out.println("Invalid input! Only numbers allowed.");
								System.out.print("Do you want to input again? (Y/N): ");
								char again = input.nextLine().toUpperCase().charAt(0);
								if(again=='Y') continue;
								else break;
							}

							int numb = 0;
							for(int i=0; i<decStr.length(); i++) {
								numb = numb * 10 + (decStr.charAt(i) - '0');
							}

							if(numb<1 || numb>3999) {
								System.out.println("Number must be between 1 and 3999.");
								System.out.print("Do you want to input again? (Y/N): ");
								char again = input.nextLine().toUpperCase().charAt(0);
								if(again=='Y') continue;
								else break;
							}

							int temp = numb;
							String roman = "";

							while(temp>=1000) { roman+="M"; temp-=1000; }
							if(temp>=900) { roman+="CM"; temp-=900; }
							if(temp>=500) { roman+= "D"; temp-=500; }
							if(temp>=400) { roman+="CD"; temp-=400; }
							while(temp>=100) { roman+="C"; temp-=100; }
							if(temp>=90) { roman+="XC"; temp-=90; }
							if(temp>=50) { roman+="L"; temp-=50; }
							if(temp>=40) { roman+="XL"; temp-=40; }
							while(temp>=10) { roman+="X"; temp-=10; }
							if(temp>=9) { roman+="IX"; temp -= 9; }
							if(temp>=5) { roman+="V"; temp -= 5; }
							if(temp>=4) { roman+="IV"; temp -= 4; }
							while(temp>=1) { roman+="I"; temp-=1; }

							System.out.println("Roman numeral: " + roman);

							System.out.print("Convert another decimal number? (Y/N): ");
							char again = input.nextLine().toUpperCase().charAt(0);
							if(again=='Y') continue;
							else break;
						}
						break;
					} else if(op == 2) {
						while(true) {
							System.out.print("\033[H\033[2J");
							System.out.flush();

							System.out.println("+------------------------------------+");
							System.out.println("|     Roman to Decimal Converter     |");
							System.out.println("+------------------------------------+");
							System.out.print("Enter Roman numeral: ");
							String romanStr = input.nextLine();

							boolean validRoman = true;
							for(int i=0; i<romanStr.length(); i++) {
								char c = romanStr.charAt(i);
								char cU = (c >= 'a' && c <= 'z') ? (char)(c - 32) : c;
								if(cU!='I' && cU!='V' && cU!='X' && cU!='L' && cU!='C' && cU!='D' && cU!='M') {
									validRoman = false;
									break;
								}
							}

							if(!validRoman) {
								System.out.println("Invalid Roman numeral!");
								System.out.print("Do you want to input again? (Y/N): ");
								char again = input.nextLine().toUpperCase().charAt(0);
								if(again == 'Y') continue;
								else break;
							}

							int result = 0;
							for(int i=0; i<romanStr.length(); i++) {
								char ch = romanStr.charAt(i);
								char chU = (ch>='a' && ch<='z') ? (char)(ch-32):ch;

								int val = (chU=='I') ? 1:
										  (chU=='V') ? 5:
										  (chU=='X') ? 10:
										  (chU=='L') ? 50:
										  (chU=='C') ? 100:
										  (chU=='D') ? 500:
										  (chU=='M') ? 1000:0;

								int valNext = 0;
								if(i+1 < romanStr.length()) {
									char ch2 = romanStr.charAt(i+1);
									char ch2U = (ch2>='a' && ch2<='z') ? (char)(ch2 - 32) : ch2;
									valNext = (ch2U=='I') ? 1:
											 (ch2U=='V') ? 5:
											 (ch2U=='X') ? 10:
											 (ch2U=='L') ? 50:
											 (ch2U=='C') ? 100:
											 (ch2U=='D') ? 500:
											 (ch2U=='M') ? 1000:0;
								}

								result = (val >= valNext) ? (result + val) : (result - val);
							}

							System.out.println("Decimal number: " + result);

							System.out.print("Convert another Roman numeral? (Y/N): ");
							char again = input.nextLine().toUpperCase().charAt(0);
							if(again=='Y') continue;
							else break;
						}
						break;
					} else {
						System.out.println("Wrong input!");
						System.out.print("Do you want to input again? (Y/N): ");
						char again = input.nextLine().toUpperCase().charAt(0);
						if(again!='Y') break;
					}
				}
				
			} else {
				
				System.out.println("Wrong input!");
				System.out.print("Do you want to input again? (Y/N): ");
				char again = input.nextLine().charAt(0);
				again = (again>='a' && again<='z') ? (char)(again - 32):again;
				if(again!='Y') break;
			}
		}
	}
}

