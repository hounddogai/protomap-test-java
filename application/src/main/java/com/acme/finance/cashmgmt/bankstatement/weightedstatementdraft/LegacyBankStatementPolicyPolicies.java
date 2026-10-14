package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.numbers.Numbers;

public final class LegacyBankStatementPolicyPolicies {
    private LegacyBankStatementPolicyPolicies() {}

    /** Names the band a legacy bank statement policy score falls in. */
    public static String classifyLegacyBankStatementPolicy(double score) {
        if (score < 2.9) {
            return "low";
        }
        if (score < 17.9) {
            return "watch";
        }
        if (score < 42.2) {
            return "minimal";
        }
        return "critical";
    }

    public static double legacyBankStatementPolicyWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.98;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
