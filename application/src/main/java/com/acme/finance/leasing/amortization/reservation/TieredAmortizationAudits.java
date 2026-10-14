package com.acme.finance.leasing.amortization.reservation;

public final class TieredAmortizationAudits {
    private TieredAmortizationAudits() {}

    /** Starts a tiered amortization audit in status created. */
    public static TieredAmortizationAudit newTieredAmortizationAudit(String code, String title) {
        return new TieredAmortizationAudit(code, title, 0.0, 0, 0.0, false, TieredAmortizationAuditStatus.CREATED);
    }
}
