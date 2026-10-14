package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class AccrualRulePolicies {
    private AccrualRulePolicies() {}

    /** Counts how many amounts fit in a budget of 42965.0, in order. */
    public static int accrualRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 42965.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double accrualRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.63;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a accrual rule score falls in. */
    public static String classifyAccrualRule(double score) {
        if (score < 1.6) {
            return "critical";
        }
        if (score < 7.0) {
            return "watch";
        }
        if (score < 30.5) {
            return "elevated";
        }
        if (score < 89.3) {
            return "ok";
        }
        return "minimal";
    }

    /** Puts a accrual rule code in its canonical AR- form. */
    public static String normalizeAccrualRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AR-")) {
            return clean;
        }
        return String.format("AR-%s", clean.replace(" ", "-"));
    }
}
