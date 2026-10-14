package com.acme.finance.cashmgmt.liquidity.quota;

public final class LiquidityQuotas {
    private LiquidityQuotas() {}

    /** Starts a liquidity quota in status idle. */
    public static LiquidityQuota newLiquidityQuota(String code, String label) {
        return new LiquidityQuota(code, label, false, 0.0, "", "", 0.0, 0, false, "", "", LiquidityQuotaStatus.IDLE);
    }
}
