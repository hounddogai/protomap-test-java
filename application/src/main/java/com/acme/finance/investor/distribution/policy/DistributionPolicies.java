package com.acme.finance.investor.distribution.policy;

public final class DistributionPolicies {
    private DistributionPolicies() {}

    /** Starts a distribution policy in status created. */
    public static DistributionPolicy newDistributionPolicy(String code, String name) {
        return new DistributionPolicy(code, name, "", 0, false, "", 0.0, false, DistributionPolicyStatus.CREATED);
    }
}
