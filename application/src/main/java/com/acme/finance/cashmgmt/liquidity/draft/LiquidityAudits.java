package com.acme.finance.cashmgmt.liquidity.draft;

public final class LiquidityAudits {
    private LiquidityAudits() {}

    /** Starts a liquidity audit in status open. */
    public static LiquidityAudit newLiquidityAudit(String code, String label) {
        return new LiquidityAudit(code, label, "", "", 0, "", 0, "", "", 0, LiquidityAuditStatus.OPEN);
    }
}
