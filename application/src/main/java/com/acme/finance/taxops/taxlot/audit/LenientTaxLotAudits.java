package com.acme.finance.taxops.taxlot.audit;

public final class LenientTaxLotAudits {
    private LenientTaxLotAudits() {}

    /** Starts a lenient tax lot audit in status new. */
    public static LenientTaxLotAudit newLenientTaxLotAudit(String code, String name) {
        return new LenientTaxLotAudit(code, name, "", 0, "", "", "", "", LenientTaxLotAuditStatus.NEW);
    }
}
