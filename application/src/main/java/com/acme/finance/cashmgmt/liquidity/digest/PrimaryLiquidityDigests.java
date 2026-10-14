package com.acme.finance.cashmgmt.liquidity.digest;

public final class PrimaryLiquidityDigests {
    private PrimaryLiquidityDigests() {}

    /** Starts a primary liquidity digest in status created. */
    public static PrimaryLiquidityDigest newPrimaryLiquidityDigest(String code, String name) {
        return new PrimaryLiquidityDigest(code, name, "", 0, "", false, PrimaryLiquidityDigestStatus.CREATED);
    }
}
