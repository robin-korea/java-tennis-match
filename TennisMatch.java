package Project;

import java.io.FileWriter;

public class TennisMatch {

	// 선수 이름
	private String player1;
	private String player2;

	// 현재 게임 포인트
	private int player1Point;
	private int player2Point;
	
	// 게임 포인트 총합
	private int player1PointSum;
	private int player2PointSum;

	// 현재 세트 게임 승수
	private int player1GameWin;
	private int player2GameWin;

	// 휙득 세트 수
	private int player1SetWin;
	private int player2SetWin;

	// 경기 세트 수
	private int totalSets;

	// 경기 승리자
	private String winner;
	
	// tieBreak 상황인지 확인
	private boolean tieBreak;
	
	// 경기 종료 여부
	private boolean finished;
	
	// 매개변수 3개 인 생성자
	public TennisMatch(int totalSets, String player1, String player2) {

		this.totalSets = totalSets;
		this.player1 = player1;
		this.player2 = player2;
	}

	// 포인트 득점
	public void pointWinner(int p) {
		
		// p가 1이면 1번 선수가 득점
		if(p == 1) {
			player1Point++;
			player1PointSum++;
		}else if (p == 2) { // 나머지 2번 선수가 득점
			player2Point++;
			player2PointSum++;
		}
		// 게임 승자가 나왔는지판별
		checkGameWinner();
		// 게임 세트 승자가 나왔는지 판별
		checkSetWinner();
	}

	// 콘솔 출력
	public void dispScoreBoard() {

		System.out.println("=".repeat(50));

		System.out.println(player1);
		System.out.println("세트 : " + player1SetWin);
		System.out.println("게임 : " + player1GameWin);
		System.out.println("포인트 : " + convertPoint(player1Point, player2Point));

		System.out.println();

		System.out.println(player2);
		System.out.println("세트 : " + player2SetWin);
		System.out.println("게임 : " + player2GameWin);
		System.out.println("포인트 : " + convertPoint(player2Point, player1Point));

		System.out.println("=".repeat(50));

	}

	// 게임 승자 판별
	private void checkGameWinner() {
		
		// 만약 타이브레이크일시 탈출
		if(tieBreak) {
			return;
		}
		
		// player1 점수가 4점 이상이고 둘의 차이가 2점 이상 날 경우 승리
		if(player1Point >= 4 &&  player1Point - player2Point >= 2) {
			player1GameWin++;
			resetPoint();
		}
		// player2 점수가 4점 이상이고 둘의 차이가 2점 이상 날 경우 승리
		else if(player2Point >= 4 &&  player2Point - player1Point >= 2) {
			player2GameWin++;
			resetPoint();
		}

	}

	// 세트 승자 판별
	private void checkSetWinner() {
		
		// 만약 player1,2 모두 게임승리가 6점인 경우 tieBreak true 로 변경
		if(!tieBreak && player1GameWin == 6 && player2GameWin == 6) {
			tieBreak = true;
			resetPoint();	
			return;
		}	
		
		// tieBreak가 true 인 경우
		if(tieBreak) {
			// player1이 player2 보다 점수가 높고 7점이상 득점하고 차이가 2점이상 날 경우 승리
			if(player1Point > player2Point && player1Point >= 7 && player1Point - player2Point >= 2) {
				player1SetWin++;
				resetSet();
				tieBreak = false;
				checkMatchWinner();
				return;
			}
			// player2 승리 조건은 로직이 완전히 동일하여 생략함
			
			// player2가 player1 보다 점수가 높고 7점이상 득점하고 차이가 2점이상 날 경우 승리
			if(player2Point > player1Point && player2Point >= 7 && player2Point - player1Point >= 2) {
				player2SetWin++;	
				resetSet();
				tieBreak = false;
				checkMatchWinner();
				return;
			}
			return;
		}
		
		// player1이 6점이상 득점하고 차가 2점 이상 날 경우 승리
		if(player1GameWin >= 6 && player1GameWin - player2GameWin >= 2) {
			player1SetWin++;
			resetSet();
			checkMatchWinner();
			return;
		}
		// player2 승리 조건은 로직이 완전히 동일하여 생략함
		
		// player2가 6점이상 득점하고 차가 2점 이상 날 경우 승리
		if(player2GameWin >= 6 && player2GameWin - player1GameWin >= 2) {
			player2SetWin++;
			resetSet();
			checkMatchWinner();
			return;
		}

	}

	// 매치 승자 판별
	private void checkMatchWinner() {
		
		// 이겨야하는 세트 수
		int setsToWin = totalSets /2 + 1;
		
		// player1의 세트가 승리 조건
		if(player1SetWin >= setsToWin) {
			winner = player1;
			finished = true;
			return;
		}
		// player2 승리 조건은 로직이 완전히 동일하여 생략함

		if(player2SetWin >= setsToWin) {
			winner = player2;
			finished = true;
			return;
		}

	}

	// 포인트 리셋
	private void resetPoint() {
		player1Point = 0;
		player2Point = 0;
	}

	// 세트 포인트 리셋
	private void resetSet() {
		player1Point = 0;
		player2Point = 0;
		player1GameWin = 0;
		player2GameWin = 0;
		tieBreak = false;
	}

	// 포인트 표시 변환
	private String convertPoint(int point, int otherPoint) {
		
		// 타이 브레이크일땐 점수로 출력
		if(tieBreak) {
			return String.valueOf(point);
		}
		
	    // 듀스 이후 상황
	    if(point >= 3 && otherPoint >= 3) {

	        // 듀스
	        if(point == otherPoint) {
	            return "40 (Deuce)";
	        }

	        // 어드밴티지
	        if(point > otherPoint) {
	            return "AD" ;
	        }
	     
	        return "40";
	    }

	    switch(point) {
	    
	        case 0: return "0";
	        case 1: return "15";
	        case 2: return "30";
	        case 3: return "40";
	        default: return "0";
	    }
	}
	

	// 끝났는지 확인
	public boolean isFinished() {
		return finished;
	}

	// 승자 가져오기
	public String getWinner() {
		return winner;
	} 

	// 파일로 저장
	public void saveWinner() {

		try (FileWriter fw = new FileWriter("tennis_result.txt", true)) {

			fw.write(player1 + " vs " + player2 + "\n");
			fw.write("세트: " + player1SetWin + " - " + player2SetWin + "\n");
			fw.write("승자: " + winner + "\n");
			fw.write(player1+" 총득점: "+player1PointSum+ "\n" );
			fw.write(player2+" 총득점: "+player2PointSum+ "\n" );
			fw.write("====================\n");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
