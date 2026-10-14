package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public final class PendingLiquidityPolicies {
    private PendingLiquidityPolicies() {}

    /** Starts a pending liquidity policy in status created. */
    public static PendingLiquidityPolicy newPendingLiquidityPolicy(String code, String name) {
        return new PendingLiquidityPolicy(code, name, 0, 0.0, 0.0, "", "", 0.0, PendingLiquidityPolicyStatus.CREATED);
    }
}
