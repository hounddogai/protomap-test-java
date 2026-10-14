package com.acme.finance.taxops.taxreturn.audit;

public final class StrictTaxReturnAudits {
    private StrictTaxReturnAudits() {}

    /** Starts a strict tax return audit in status created. */
    public static StrictTaxReturnAudit newStrictTaxReturnAudit(String code, String title) {
        return new StrictTaxReturnAudit(code, title, "", "", false, "", 0.0, StrictTaxReturnAuditStatus.CREATED);
    }
}
