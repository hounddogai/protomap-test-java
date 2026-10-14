package com.acme.finance.taxops.taxreturn.assignment;

public final class TaxReturnAgreements {
    private TaxReturnAgreements() {}

    /** Starts a tax return agreement in status proposed. */
    public static TaxReturnAgreement newTaxReturnAgreement(String code, String name) {
        return new TaxReturnAgreement(code, name, 0, "", "", false, "", 0.0, 0, 0.0, TaxReturnAgreementStatus.PROPOSED);
    }
}
