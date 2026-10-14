package com.acme.finance.fpna.allocation.summary;

public final class SeasonalAllocationPolicies {
    private SeasonalAllocationPolicies() {}

    /** Starts a seasonal allocation policy in status open. */
    public static SeasonalAllocationPolicy newSeasonalAllocationPolicy(String code, String name) {
        return new SeasonalAllocationPolicy(code, name, 0, 0.0, 0, "", 0, SeasonalAllocationPolicyStatus.OPEN);
    }
}
