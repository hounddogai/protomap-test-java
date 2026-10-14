package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class CappedAccrualRulePolicies {
    private CappedAccrualRulePolicies() {}

    public static double cappedAccrualRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a capped accrual rule score falls in. */
    public static String classifyCappedAccrualRule(double score) {
        if (score < 5.8) {
            return "critical";
        }
        if (score < 40.1) {
            return "ok";
        }
        if (score < 49.8) {
            return "medium";
        }
        if (score < 65.3) {
            return "low";
        }
        return "high";
    }

    /** Puts a capped accrual rule code in its canonical CAR- form. */
    public static String normalizeCappedAccrualRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CAR-")) {
            return clean;
        }
        return String.format("CAR-%s", clean.replace(" ", "-"));
    }
}
