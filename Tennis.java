package Project;

import java.util.Random;
import java.util.Scanner;

public class Tennis {

	public static void main(String[] args) {
		
		Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        
        int totalSets = 0;
        int mode = 0;
        String player1 = "";
        String player2 = "";
        String regex = "^[가-힣a-zA-Z]{2,10}$";
        
        
        while(true) {

            System.out.print("경기의 세트 수를 입력해주세요 (3 또는 5): ");
            
            try {
            	String input = sc.next();
            	
            	totalSets = Integer.parseInt(input);
            	
            	if(totalSets == 3 || totalSets == 5) {
            		break;
            	}      	
            	System.out.println("3 또는 5만 입력 가능합니다.");
				
			} catch (NumberFormatException e) {
				System.out.println("문자가 입력되었습니다. 숫자만 입력 가능합니다.");
			}
           
        }
             
        while(true) {

            System.out.print("경기 종류 선택 (1. 단식 / 2. 복식): ");

            try {

                String input = sc.next();

                mode = Integer.parseInt(input);

                if(mode == 1 || mode == 2) {
                    break;
                }

                System.out.println("1 또는 2만 입력 가능합니다.");

            } catch (NumberFormatException e) {

                System.out.println("숫자만 입력 가능합니다.");

            }
        }
        
        if(mode == 1) {

            while(true) {
                System.out.print("1번 선수를 입력해주세요(한글/영문(2~10자)만 가능): ");
                player1 = sc.next();

                if(player1.matches(regex)) {
                    break;
                }
                System.out.println("잘못된 입력입니다. 한글/영문만 입력해 주세요.");
            }
            // 2번 선수 입력 로직이 완전히 동일하여 생략
            
            while(true) {
                System.out.print("2번 선수를 입력해주세요(한글/영문(2~10자)만 가능): ");
                player2 = sc.next();

                if(player2.matches(regex)) {
                    break;
                }
                System.out.println("잘못된 입력입니다. 한글/영문만 입력해 주세요.");
            }

        }
        else if(mode == 2) {

            String p1_1 = "";
            String p1_2 = "";

            String p2_1 = "";
            String p2_2 = "";

            while(true) {
                System.out.print("1팀 첫번째 선수를 입력해주세요(한글/영문(2~10자)만 가능): ");
                p1_1 = sc.next();

                if(p1_1.matches(regex)) {
                    break;
                }
                System.out.println("잘못된 입력입니다. 한글/영문만 입력해 주세요.");
            }
            // 나머지 선수 입력 로직이 완전히 동일하여 생략

            while(true) {
                System.out.print("1팀 두번째 선수를 입력해주세요(한글/영문(2~10자)만 가능): ");
                p1_2 = sc.next();

                if(p1_2.matches(regex)) {
                    break;
                }
                System.out.println("잘못된 입력입니다. 한글/영문만 입력해 주세요.");
            }

            while(true) {
                System.out.print("2팀 첫번째 선수를 입력해주세요(한글/영문(2~10자)만 가능): ");
                p2_1 = sc.next();

                if(p2_1.matches(regex)) {
                    break;
                }
                System.out.println("잘못된 입력입니다. 한글/영문만 입력해 주세요.");
            }

            while(true) {
                System.out.print("2팀 두번째 선수를 입력해주세요(한글/영문(2~10자)만 가능): ");
                p2_2 = sc.next();

                if(p2_2.matches(regex)) {
                    break;
                }
                System.out.println("잘못된 입력입니다. 한글/영문만 입력해 주세요.");
            }

            player1 = p1_1 + "/" + p1_2;
            player2 = p2_1 + "/" + p2_2;

        }
        
		TennisMatch match = new TennisMatch(totalSets,player1,player2);
        
        System.out.println("테니스 경기 시작");
        System.out.println(player1 + " vs " + player2);
        
        while(!match.isFinished()) {
        	
        	int winner = rand.nextInt(2)+1;
        	
        	match.pointWinner(winner);
        	match.dispScoreBoard();
        }
        
        System.out.println("경기 종료");
		System.out.println("우승자: " + match.getWinner());
		
		if(match.isFinished()) {
			match.saveWinner();
		}
		
		sc.close();
	}

}
