package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.numbers.Numbers;

public final class RegionalAccrualClaimPolicies {
    private RegionalAccrualClaimPolicies() {}

    public static String regionalAccrualClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a regional accrual claim score falls in. */
    public static String classifyRegionalAccrualClaim(double score) {
        if (score < 13.7) {
            return "low";
        }
        if (score < 18.8) {
            return "elevated";
        }
        if (score < 22.7) {
            return "critical";
        }
        if (score < 89.1) {
            return "medium";
        }
        return "watch";
    }

    public static int regionalAccrualClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }
}
