package chap_06;

import java.util.SortedMap;

public class _Quiz_06 {
public static String getHiddenData(String data, int index){
    String hiddenData = data.substring(0, index); // 정나르 -> 정
    for (int i = 0; i < data.length() - index; i++) {
        hiddenData += "*"; // 정**
    }
    return hiddenData;
}

    public static void main(String[] args) {
        String name = "정나르"; // 이름
        String id = "230215-4165411"; // 주민등록번호
        String phoneNumber = "010-1234-5678"; // 전화번호

        System.out.println("이름 : " + getHiddenData(name, 1)); // 개인정보, 비공개 시작 위치
        System.out.println("주민등록번호 : " + getHiddenData(id, 8));
        System.out.println("전화번호 : " + getHiddenData(phoneNumber, 9));
    }
}
