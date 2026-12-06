package com.kitarou.tokei;

import java.time.LocalDate;

/** 干支（日と年） */
final class Eto {
    private Eto() {}

    private static final String STEM = "甲乙丙丁戊己庚辛壬癸";
    private static final String BRANCH = "子丑寅卯辰巳午未申酉戌亥";
    private static final String[] ANIMAL = {"ねずみ", "うし", "とら", "う", "たつ", "み",
            "うま", "ひつじ", "さる", "とり", "いぬ", "い"};

    // 2000年1月1日は 戊午（つちのえうま）の日
    private static int dayIndex(LocalDate d) {
        long n = d.toEpochDay() - LocalDate.of(2000, 1, 1).toEpochDay();
        return (int) Math.floorMod(n + 54, 60L); // 戊午 = 60干支の54番目（甲子=0）
    }

    /** 日の十二支（例：寅） */
    static String dayBranch(LocalDate d) {
        return String.valueOf(BRANCH.charAt(dayIndex(d) % 12));
    }

    /** 日の干支（例：甲寅（とら）） */
    static String dayFull(LocalDate d) {
        int i = dayIndex(d);
        return "" + STEM.charAt(i % 10) + BRANCH.charAt(i % 12) + "（" + ANIMAL[i % 12] + "）";
    }

    /** 年の干支（例：丙午） */
    static String year(int y) {
        int i = Math.floorMod(y - 1984, 60); // 1984年は甲子
        return "" + STEM.charAt(i % 10) + BRANCH.charAt(i % 12);
    }
}
