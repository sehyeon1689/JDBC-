package edu.kh.jdbc.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import edu.kh.jdbc.model.dto.User;
import edu.kh.jdbc.model.service.UserService;

//View : 사용자와 직접 상호작용하는 화면(UI)를 담당,
//(사용자에게) 입력을 받고 결과를 출력하는 역할
public class UserView {

	private UserService service = new UserService();

	private Scanner sc = new Scanner(System.in);

	public void mainMenu() {

		int input = 0;

		do {
			try {

				System.out.println("\n===== User 관리 프로그램 =====\n");
				System.out.println("1. 학생 등록(INSERT)");// 새로운 학생 정보 삽입
				System.out.println("2. 학생 전체 조회(SELECT)");// 모든 학생 정보 조회
				System.out.println("3. 학생 정보 수정(UPDATE)");// 이름, 나이, 전공 변경 가능
				System.out.println("4. 학생 삭제(DELETE)");// 학번 기준 삭제
				System.out.println("5. 전공별 학생 조회(SELECT)");// 특정 전공 학생만 필터링 조회
				System.out.println("0. 프로그램 종료");

				System.out.print("메뉴 선택 : ");
				input = sc.nextInt();
				sc.nextLine(); // 버퍼에 남은 개행문자 제거

				switch (input) {
				case 1:
					insertStd();
					break;
				case 2:
					selectAll();
					break;
				case 3:
					updateStd();
					break;
				case 4:
					deleteStd();
					break;
				case 5:
					selectStd();
					break;
				case 0:
					System.out.println("\n[프로그램 종료]\n");
					break;
				default:
					System.out.println("\n[메뉴 번호만 입력하세요]\n");
				}

				System.out.println("\n-------------------------------------\n");

			} catch (InputMismatchException e) {

				System.out.println("\n***잘못 입력 하셨습니다***\n");

				input = -1;
				sc.nextLine();

			} catch (Exception e) {
				e.printStackTrace();
			}

		} while (input != 0);
	}

	/**
	 * 1. 학생 등록(INSERT)");//새로운 학생 정보 삽입
	 * 
	 * @throws Exception
	 */
	private void insertStd() throws Exception {

		System.out.println("\n====1.학생 등록===\n");

		System.out.print(" 학생 이름 : ");
		String stdName = sc.next();

		System.out.print(" 학생 나이 : ");
		String stdAge = sc.next();

		System.out.print(" 학생 전공 : ");
		String major = sc.next();

		User user = new User();

		user.setStdName(stdName);
		user.setStdAge(stdAge);
		user.setMajor(major);

		int result = service.insertStd(user);

		if (result > 0) {
			System.out.println("\n" + stdName + "사용자가 등록되었습니다.\n");

		} else {
			System.out.println("\n 등록 실패 \n");
		}
	}

	/**
	 * 2. 학생 전체 조회(SELECT)");//모든 학생 정보 조회
	 * 
	 * @throws Exception
	 */
	private void selectAll() throws Exception {

		System.out.println("\n====2. 학생 전체 조회====\n");

		List<User> userList = service.selectAll();

		if (userList.isEmpty()) {

			System.out.println("\n조회결과 없습니다\n");
			return;
		}

		for (User user : userList) {

			System.out.println(user);

		}

	}

	/**
	 * 3. 학생 정보 수정(UPDATE)");//이름, 나이, 전공 변경 가능
	 * @throws Exception 
	 */
	private void updateStd() throws Exception {

		System.out.println("\n===3. 정보 수정(UPDATE)(이름, 나이, 전공)===\n");

		System.out.println(" 수정할 학생의 학번 : ");
		String stdNo = sc.next();

		int findStd = service.findStd(stdNo);

		if (findStd == 0) {
			System.out.println("일치하는 정보가 아닙니다");
		}
		

		System.out.println(" 이름 : ");
		String stdName = sc.next();

		System.out.println(" 나이 : ");
		String stdAge = sc.next();

		System.out.println(" 전공 : ");
		String major = sc.next();

		User user = new User();

		user.setStdName(stdName);
		user.setStdAge(stdAge);
		user.setMajor(major);

	}

	/**
	 * 4. 학생 삭제(DELETE)");//학번 기준 삭제
	 */
	private void deleteStd() {

	}

	/**
	 * 5. 전공별 학생 조회(SELECT)");//특정 전공 학생만 필터링 조회
	 */
	private void selectStd() {

	}

}
