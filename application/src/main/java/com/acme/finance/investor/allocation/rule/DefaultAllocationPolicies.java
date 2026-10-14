package com.acme.finance.investor.allocation.rule;

public final class DefaultAllocationPolicies {
    private DefaultAllocationPolicies() {}

    /** Starts a default allocation policy in status requested. */
    public static DefaultAllocationPolicy newDefaultAllocationPolicy(String code, String title) {
        return new DefaultAllocationPolicy(
                code,
                title,
                "",
                0,
                0.0,
                "",
                "",
                0.0,
                DefaultAllocationPolicyStatus.REQUESTED);
    }
}
