package com.acme.finance.taxops.filing.recorditem;

public final class TieredFilingAgreements {
    private TieredFilingAgreements() {}

    /** Starts a tiered filing agreement in status created. */
    public static TieredFilingAgreement newTieredFilingAgreement(String code, String name) {
        return new TieredFilingAgreement(code, name, "", "", 0, TieredFilingAgreementStatus.CREATED);
    }
}
