package com.acme.finance.taxops.taxlot.bundle;

public final class AdaptiveTaxLotDrafts {
    private AdaptiveTaxLotDrafts() {}

    /** Starts a adaptive tax lot draft in status created. */
    public static AdaptiveTaxLotDraft newAdaptiveTaxLotDraft(String code, String title) {
        return new AdaptiveTaxLotDraft(code, title, 0.0, "", 0.0, 0, "", "", AdaptiveTaxLotDraftStatus.CREATED);
    }
}
