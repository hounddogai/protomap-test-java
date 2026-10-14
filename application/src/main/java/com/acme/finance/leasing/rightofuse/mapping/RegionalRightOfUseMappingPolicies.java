package com.acme.finance.leasing.rightofuse.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RegionalRightOfUseMappingPolicies {
    private RegionalRightOfUseMappingPolicies() {}

    /** Puts a regional right of use mapping code in its canonical RROUM- form. */
    public static String normalizeRegionalRightOfUseMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RROUM-")) {
            return clean;
        }
        return String.format("RROUM-%s", clean.replace(" ", "-"));
    }

    public static double regionalRightOfUseMappingWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a regional right of use mapping score falls in. */
    public static String classifyRegionalRightOfUseMapping(double score) {
        if (score < 15.1) {
            return "high";
        }
        if (score < 52.1) {
            return "ok";
        }
        if (score < 57.1) {
            return "elevated";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 73702.0, in order. */
    public static int regionalRightOfUseMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73702.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
