package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class LimitBreachAdjustmentPolicies {
    private LimitBreachAdjustmentPolicies() {}

    /** Counts how many amounts fit in a budget of 6847.0, in order. */
    public static int limitBreachAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6847.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a limit breach adjustment score falls in. */
    public static String classifyLimitBreachAdjustment(double score) {
        if (score < 19.8) {
            return "ok";
        }
        if (score < 40.9) {
            return "critical";
        }
        if (score < 97.3) {
            return "elevated";
        }
        return "high";
    }

    public static double limitBreachAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.4;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a limit breach adjustment code in its canonical LBA- form. */
    public static String normalizeLimitBreachAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LBA-")) {
            return clean;
        }
        return String.format("LBA-%s", clean.replace(" ", "-"));
    }
}
