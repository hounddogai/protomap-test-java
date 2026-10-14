package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.numbers.Numbers;

public final class TieredNavProposalPolicies {
    private TieredNavProposalPolicies() {}

    public static int tieredNavProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String tieredNavProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
