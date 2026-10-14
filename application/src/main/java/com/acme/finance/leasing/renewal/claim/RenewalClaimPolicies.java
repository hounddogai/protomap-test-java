package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.numbers.Numbers;

public final class RenewalClaimPolicies {
    private RenewalClaimPolicies() {}

    public static int renewalClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static String renewalClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
