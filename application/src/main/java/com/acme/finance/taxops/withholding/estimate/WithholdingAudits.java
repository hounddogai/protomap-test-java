package com.acme.finance.taxops.withholding.estimate;

public final class WithholdingAudits {
    private WithholdingAudits() {}

    /** Starts a withholding audit in status new. */
    public static WithholdingAudit newWithholdingAudit(String code, String label) {
        return new WithholdingAudit(code, label, 0, 0, "", "", "", 0, WithholdingAuditStatus.NEW);
    }
}
