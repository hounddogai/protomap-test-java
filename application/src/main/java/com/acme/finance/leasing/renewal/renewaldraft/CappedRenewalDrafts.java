package com.acme.finance.leasing.renewal.renewaldraft;

public final class CappedRenewalDrafts {
    private CappedRenewalDrafts() {}

    /** Starts a capped renewal draft in status planned. */
    public static CappedRenewalDraft newCappedRenewalDraft(String code, String name) {
        return new CappedRenewalDraft(code, name, "", 0.0, 0.0, 0, CappedRenewalDraftStatus.PLANNED);
    }
}
