package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RightOfUseNoticePolicies {
    private RightOfUseNoticePolicies() {}

    public static String rightOfUseNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a right of use notice code in its canonical ROUN- form. */
    public static String normalizeRightOfUseNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUN-")) {
            return clean;
        }
        return String.format("ROUN-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 78177.0, in order. */
    public static int rightOfUseNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 78177.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
