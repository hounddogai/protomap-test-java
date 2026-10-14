package com.acme.finance.cashmgmt.cashposition.audit;

public final class TieredCashPositionAudits {
    private TieredCashPositionAudits() {}

    /** Starts a tiered cash position audit in status planned. */
    public static TieredCashPositionAudit newTieredCashPositionAudit(String code, String title) {
        return new TieredCashPositionAudit(code, title, "", "", "", 0.0, TieredCashPositionAuditStatus.PLANNED);
    }
}
