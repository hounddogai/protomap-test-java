package com.acme.finance.cashmgmt.liquidity.group;

public final class CappedLiquidityDigests {
    private CappedLiquidityDigests() {}

    /** Starts a capped liquidity digest in status idle. */
    public static CappedLiquidityDigest newCappedLiquidityDigest(String code, String title) {
        return new CappedLiquidityDigest(code, title, "", 0, 0, "", "", 0.0, 0.0, 0, CappedLiquidityDigestStatus.IDLE);
    }
}
