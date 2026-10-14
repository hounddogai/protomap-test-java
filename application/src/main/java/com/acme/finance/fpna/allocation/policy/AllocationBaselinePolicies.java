package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.numbers.Numbers;

public final class AllocationBaselinePolicies {
    private AllocationBaselinePolicies() {}

    public static String allocationBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int allocationBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }
}
