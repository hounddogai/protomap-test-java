package com.acme.finance.leasing.renewal.renewalschedule;

public final class RenewalDrafts {
    private RenewalDrafts() {}

    /** Starts a renewal draft in status proposed. */
    public static RenewalDraft newRenewalDraft(String code, String name) {
        return new RenewalDraft(code, name, "", 0.0, 0.0, "", 0, "", 0, false, RenewalDraftStatus.PROPOSED);
    }
}
