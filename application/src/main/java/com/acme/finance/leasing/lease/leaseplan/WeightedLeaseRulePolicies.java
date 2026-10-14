package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedLeaseRulePolicies {
    private WeightedLeaseRulePolicies() {}

    /** Names the band a weighted lease rule score falls in. */
    public static String classifyWeightedLeaseRule(double score) {
        if (score < 2.5) {
            return "high";
        }
        if (score < 91.4) {
            return "elevated";
        }
        return "critical";
    }

    public static double weightedLeaseRuleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.94;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a weighted lease rule code in its canonical WLR- form. */
    public static String normalizeWeightedLeaseRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WLR-")) {
            return clean;
        }
        return String.format("WLR-%s", clean.replace(" ", "-"));
    }
}
