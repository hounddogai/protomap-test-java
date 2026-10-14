package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PolicyBreachCyclePolicies {
    private PolicyBreachCyclePolicies() {}

    public static String policyBreachCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a policy breach cycle score falls in. */
    public static String classifyPolicyBreachCycle(double score) {
        if (score < 32.2) {
            return "medium";
        }
        if (score < 35.5) {
            return "elevated";
        }
        if (score < 73.5) {
            return "critical";
        }
        if (score < 92.2) {
            return "high";
        }
        return "ok";
    }

    /** Puts a policy breach cycle code in its canonical PBC- form. */
    public static String normalizePolicyBreachCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBC-")) {
            return clean;
        }
        return String.format("PBC-%s", clean.replace(" ", "-"));
    }
}
