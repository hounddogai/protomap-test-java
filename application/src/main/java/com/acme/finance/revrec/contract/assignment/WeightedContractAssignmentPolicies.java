package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class WeightedContractAssignmentPolicies {
    private WeightedContractAssignmentPolicies() {}

    public static String weightedContractAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a weighted contract assignment code in its canonical WCA- form. */
    public static String normalizeWeightedContractAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WCA-")) {
            return clean;
        }
        return String.format("WCA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a weighted contract assignment score falls in. */
    public static String classifyWeightedContractAssignment(double score) {
        if (score < 5.9) {
            return "watch";
        }
        if (score < 64.5) {
            return "critical";
        }
        if (score < 74.4) {
            return "elevated";
        }
        return "medium";
    }
}
