package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

public final class LiquidityPolicies {
    private LiquidityPolicies() {}

    /** Starts a liquidity policy in status planned. */
    public static LiquidityPolicy newLiquidityPolicy(String code, String name) {
        return new LiquidityPolicy(code, name, "", "", "", 0, "", 0.0, 0, 0, "", LiquidityPolicyStatus.PLANNED);
    }
}
