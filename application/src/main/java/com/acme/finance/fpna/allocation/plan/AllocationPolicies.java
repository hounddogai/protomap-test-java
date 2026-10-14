package com.acme.finance.fpna.allocation.plan;

import java.util.HashMap;

public final class AllocationPolicies {
    private AllocationPolicies() {}

    /** Starts a allocation policy in status open. */
    public static AllocationPolicy newAllocationPolicy(String code, String label) {
        return new AllocationPolicy(code, label, 0.0, new HashMap<>(), 0.0, AllocationPolicyStatus.OPEN);
    }
}
