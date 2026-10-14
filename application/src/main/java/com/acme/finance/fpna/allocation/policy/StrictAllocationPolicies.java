package com.acme.finance.fpna.allocation.policy;

public final class StrictAllocationPolicies {
    private StrictAllocationPolicies() {}

    /** Starts a strict allocation policy in status requested. */
    public static StrictAllocationPolicy newStrictAllocationPolicy(String code, String name) {
        return new StrictAllocationPolicy(
                code,
                name,
                "",
                false,
                0,
                0.0,
                "",
                0.0,
                StrictAllocationPolicyStatus.REQUESTED);
    }
}
