package com.acme.finance.leasing.renewal.draft;

public final class RegionalRenewalDrafts {
    private RegionalRenewalDrafts() {}

    /** Starts a regional renewal draft in status draft. */
    public static RegionalRenewalDraft newRegionalRenewalDraft(String code, String label) {
        return new RegionalRenewalDraft(code, label, "", 0.0, 0, 0.0, RegionalRenewalDraftStatus.DRAFT);
    }
}
