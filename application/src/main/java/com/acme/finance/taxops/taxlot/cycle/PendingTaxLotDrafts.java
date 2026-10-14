package com.acme.finance.taxops.taxlot.cycle;

public final class PendingTaxLotDrafts {
    private PendingTaxLotDrafts() {}

    /** Starts a pending tax lot draft in status proposed. */
    public static PendingTaxLotDraft newPendingTaxLotDraft(String code, String name) {
        return new PendingTaxLotDraft(code, name, 0.0, 0.0, 0, "", 0, "", 0.0, 0.0, PendingTaxLotDraftStatus.PROPOSED);
    }
}
