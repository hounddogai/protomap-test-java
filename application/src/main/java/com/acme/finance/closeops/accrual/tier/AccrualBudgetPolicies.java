package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class AccrualBudgetPolicies {
    private AccrualBudgetPolicies() {}

    /** Names the band a accrual budget score falls in. */
    public static String classifyAccrualBudget(double score) {
        if (score < 15.7) {
            return "ok";
        }
        if (score < 31.5) {
            return "low";
        }
        if (score < 45.7) {
            return "elevated";
        }
        if (score < 64.4) {
            return "critical";
        }
        return "watch";
    }

    /** Puts a accrual budget code in its canonical AB- form. */
    public static String normalizeAccrualBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AB-")) {
            return clean;
        }
        return String.format("AB-%s", clean.replace(" ", "-"));
    }

    public static String accrualBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
