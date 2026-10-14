package com.acme.finance.taxops.taxreturn.returnaudit;

public final class FallbackTaxReturnAudits {
    private FallbackTaxReturnAudits() {}

    /** Starts a fallback tax return audit in status created. */
    public static FallbackTaxReturnAudit newFallbackTaxReturnAudit(String code, String title) {
        return new FallbackTaxReturnAudit(code, title, 0.0, "", 0, 0, 0, FallbackTaxReturnAuditStatus.CREATED);
    }
}
