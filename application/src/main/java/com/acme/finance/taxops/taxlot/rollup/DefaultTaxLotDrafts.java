package com.acme.finance.taxops.taxlot.rollup;

public final class DefaultTaxLotDrafts {
    private DefaultTaxLotDrafts() {}

    /** Starts a default tax lot draft in status open. */
    public static DefaultTaxLotDraft newDefaultTaxLotDraft(String code, String label) {
        return new DefaultTaxLotDraft(code, label, "", "", "", 0, DefaultTaxLotDraftStatus.OPEN);
    }
}
