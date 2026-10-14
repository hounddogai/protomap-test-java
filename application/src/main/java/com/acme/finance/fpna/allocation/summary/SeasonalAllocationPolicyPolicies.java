package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SeasonalAllocationPolicyPolicies {
    private SeasonalAllocationPolicyPolicies() {}

    /** Counts how many amounts fit in a budget of 97782.0, in order. */
    public static int seasonalAllocationPolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97782.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a seasonal allocation policy code in its canonical SAP- form. */
    public static String normalizeSeasonalAllocationPolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SAP-")) {
            return clean;
        }
        return String.format("SAP-%s", clean.replace(" ", "-"));
    }

    /** Names the band a seasonal allocation policy score falls in. */
    public static String classifySeasonalAllocationPolicy(double score) {
        if (score < 16.3) {
            return "low";
        }
        if (score < 43.9) {
            return "medium";
        }
        if (score < 70.2) {
            return "minimal";
        }
        if (score < 85.7) {
            return "elevated";
        }
        return "high";
    }

    public static String seasonalAllocationPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
