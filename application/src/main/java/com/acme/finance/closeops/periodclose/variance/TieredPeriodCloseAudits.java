package com.acme.finance.closeops.periodclose.variance;

public final class TieredPeriodCloseAudits {
    private TieredPeriodCloseAudits() {}

    /** Starts a tiered period close audit in status new. */
    public static TieredPeriodCloseAudit newTieredPeriodCloseAudit(String code, String label) {
        return new TieredPeriodCloseAudit(
                code,
                label,
                0,
                0.0,
                0.0,
                "",
                "",
                0,
                "",
                "",
                "",
                TieredPeriodCloseAuditStatus.NEW);
    }
}
