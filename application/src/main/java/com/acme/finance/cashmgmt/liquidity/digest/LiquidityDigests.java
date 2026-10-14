package com.acme.finance.cashmgmt.liquidity.digest;

public final class LiquidityDigests {
    private LiquidityDigests() {}

    /** Starts a liquidity digest in status created. */
    public static LiquidityDigest newLiquidityDigest(String code, String label) {
        return new LiquidityDigest(code, label, "", 0, 0, "", "", 0.0, 0, "", LiquidityDigestStatus.CREATED);
    }
}
