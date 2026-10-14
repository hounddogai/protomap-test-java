package com.acme.finance.cashmgmt.liquidity.entry;

public final class SeasonalLiquidityAudits {
    private SeasonalLiquidityAudits() {}

    /** Starts a seasonal liquidity audit in status created. */
    public static SeasonalLiquidityAudit newSeasonalLiquidityAudit(String code, String name) {
        return new SeasonalLiquidityAudit(code, name, 0.0, "", 0.0, 0.0, "", SeasonalLiquidityAuditStatus.CREATED);
    }
}
