package com.acme.finance.investor.allocation.profile;

public final class AllocationPolicies {
    private AllocationPolicies() {}

    /** Starts a allocation policy in status new. */
    public static AllocationPolicy newAllocationPolicy(String code, String label) {
        return new AllocationPolicy(code, label, "", 0.0, 0, 0.0, 0.0, AllocationPolicyStatus.NEW);
    }
}
