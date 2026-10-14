package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;
import java.util.Locale;

public final class RightOfUseAssignmentPolicies {
    private RightOfUseAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 9662.0, in order. */
    public static int rightOfUseAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 9662.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a right of use assignment code in its canonical ROUA- form. */
    public static String normalizeRightOfUseAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUA-")) {
            return clean;
        }
        return String.format("ROUA-%s", clean.replace(" ", "-"));
    }
}
