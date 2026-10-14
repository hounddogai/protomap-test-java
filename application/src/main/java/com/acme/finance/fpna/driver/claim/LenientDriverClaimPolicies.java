package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientDriverClaimPolicies {
    private LenientDriverClaimPolicies() {}

    public static String lenientDriverClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a lenient driver claim score falls in. */
    public static String classifyLenientDriverClaim(double score) {
        if (score < 18.9) {
            return "ok";
        }
        if (score < 53.5) {
            return "high";
        }
        if (score < 59.2) {
            return "medium";
        }
        return "critical";
    }
}
