package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PolicyBreachBatchPolicies {
    private PolicyBreachBatchPolicies() {}

    /** Names the band a policy breach batch score falls in. */
    public static String classifyPolicyBreachBatch(double score) {
        if (score < 63.1) {
            return "medium";
        }
        if (score < 74.4) {
            return "elevated";
        }
        return "watch";
    }

    /** Puts a policy breach batch code in its canonical PBB- form. */
    public static String normalizePolicyBreachBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBB-")) {
            return clean;
        }
        return String.format("PBB-%s", clean.replace(" ", "-"));
    }

    public static double policyBreachBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.85;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
