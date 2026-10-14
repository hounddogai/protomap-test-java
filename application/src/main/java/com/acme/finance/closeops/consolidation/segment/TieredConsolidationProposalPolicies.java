package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.numbers.Numbers;

public final class TieredConsolidationProposalPolicies {
    private TieredConsolidationProposalPolicies() {}

    public static String tieredConsolidationProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int tieredConsolidationProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
