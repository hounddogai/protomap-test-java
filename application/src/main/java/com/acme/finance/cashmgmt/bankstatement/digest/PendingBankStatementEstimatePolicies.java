package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.numbers.Numbers;

public final class PendingBankStatementEstimatePolicies {
    private PendingBankStatementEstimatePolicies() {}

    public static double pendingBankStatementEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a pending bank statement estimate score falls in. */
    public static String classifyPendingBankStatementEstimate(double score) {
        if (score < 56.0) {
            return "critical";
        }
        if (score < 70.3) {
            return "watch";
        }
        return "minimal";
    }
}
