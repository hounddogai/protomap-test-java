package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SpendLimitAssignmentPolicies {
    private SpendLimitAssignmentPolicies() {}

    /** Names the band a spend limit assignment score falls in. */
    public static String classifySpendLimitAssignment(double score) {
        if (score < 21.0) {
            return "low";
        }
        if (score < 64.4) {
            return "watch";
        }
        if (score < 93.4) {
            return "medium";
        }
        if (score < 99.2) {
            return "elevated";
        }
        return "minimal";
    }

    /** Puts a spend limit assignment code in its canonical SLA- form. */
    public static String normalizeSpendLimitAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SLA-")) {
            return clean;
        }
        return String.format("SLA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 89317.0, in order. */
    public static int spendLimitAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89317.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String spendLimitAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
