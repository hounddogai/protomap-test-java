package com.acme.finance.cashmgmt.liquidity.allocation;

public final class CappedLiquidityPolicies {
    private CappedLiquidityPolicies() {}

    /** Starts a capped liquidity policy in status new. */
    public static CappedLiquidityPolicy newCappedLiquidityPolicy(String code, String label) {
        return new CappedLiquidityPolicy(code, label, "", 0.0, "", 0, 0, 0, CappedLiquidityPolicyStatus.NEW);
    }
}
