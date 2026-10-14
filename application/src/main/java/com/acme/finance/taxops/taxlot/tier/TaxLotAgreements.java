package com.acme.finance.taxops.taxlot.tier;

public final class TaxLotAgreements {
    private TaxLotAgreements() {}

    /** Starts a tax lot agreement in status requested. */
    public static TaxLotAgreement newTaxLotAgreement(String code, String label) {
        return new TaxLotAgreement(code, label, 0, 0, "", "", TaxLotAgreementStatus.REQUESTED);
    }
}
