package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.numbers.Numbers;

public final class GlobalApprovalChainProfilePolicies {
    private GlobalApprovalChainProfilePolicies() {}

    /** Names the band a global approval chain profile score falls in. */
    public static String classifyGlobalApprovalChainProfile(double score) {
        if (score < 22.1) {
            return "low";
        }
        if (score < 47.0) {
            return "critical";
        }
        return "elevated";
    }

    public static String globalApprovalChainProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
