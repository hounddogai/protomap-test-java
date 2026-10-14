package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.numbers.Numbers;

public final class PolicyBreachClaimPolicies {
    private PolicyBreachClaimPolicies() {}

    public static int policyBreachClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static String policyBreachClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
