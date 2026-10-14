package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.numbers.Numbers;

public final class LenientRightOfUseTierPolicies {
    private LenientRightOfUseTierPolicies() {}

    public static int lenientRightOfUseTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static String lenientRightOfUseTierBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
