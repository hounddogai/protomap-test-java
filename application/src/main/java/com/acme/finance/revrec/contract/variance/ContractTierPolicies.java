package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.numbers.Numbers;

public final class ContractTierPolicies {
    private ContractTierPolicies() {}

    public static String contractTierBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static int contractTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
