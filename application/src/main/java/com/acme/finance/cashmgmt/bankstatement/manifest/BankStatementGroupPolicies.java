package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.numbers.Numbers;

public final class BankStatementGroupPolicies {
    private BankStatementGroupPolicies() {}

    public static int bankStatementGroupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double bankStatementGroupWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
