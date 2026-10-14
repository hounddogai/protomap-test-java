package com.acme.finance.taxops.taxlot.group;

public final class TaxLotAudits {
    private TaxLotAudits() {}

    /** Starts a tax lot audit in status new. */
    public static TaxLotAudit newTaxLotAudit(String code, String name) {
        return new TaxLotAudit(code, name, "", 0, false, 0.0, TaxLotAuditStatus.NEW);
    }
}
