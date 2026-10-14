package com.acme.finance.taxops.taxreturn.recorditem;

public final class TaxReturnDrafts {
    private TaxReturnDrafts() {}

    /** Starts a tax return draft in status planned. */
    public static TaxReturnDraft newTaxReturnDraft(String code, String title) {
        return new TaxReturnDraft(code, title, "", 0.0, "", 0.0, 0.0, 0.0, 0.0, "", TaxReturnDraftStatus.PLANNED);
    }
}
