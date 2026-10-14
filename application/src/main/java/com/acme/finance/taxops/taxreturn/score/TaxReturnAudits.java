package com.acme.finance.taxops.taxreturn.score;

public final class TaxReturnAudits {
    private TaxReturnAudits() {}

    /** Starts a tax return audit in status new. */
    public static TaxReturnAudit newTaxReturnAudit(String code, String name) {
        return new TaxReturnAudit(code, name, "", "", 0.0, 0, "", 0.0, "", "", TaxReturnAuditStatus.NEW);
    }
}
