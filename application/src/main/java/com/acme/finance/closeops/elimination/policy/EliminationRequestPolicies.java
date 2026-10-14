package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.numbers.Numbers;

public final class EliminationRequestPolicies {
    private EliminationRequestPolicies() {}

    public static String eliminationRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a elimination request score falls in. */
    public static String classifyEliminationRequest(double score) {
        if (score < 22.2) {
            return "ok";
        }
        if (score < 45.6) {
            return "medium";
        }
        return "low";
    }
}
