package com.acme.finance.taxops.taxlot.exception;

public final class TaxLotDrafts {
    private TaxLotDrafts() {}

    /** Starts a tax lot draft in status idle. */
    public static TaxLotDraft newTaxLotDraft(String code, String name) {
        return new TaxLotDraft(code, name, 0.0, "", "", TaxLotDraftStatus.IDLE);
    }
}
