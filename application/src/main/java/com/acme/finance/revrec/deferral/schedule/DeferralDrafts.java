package com.acme.finance.revrec.deferral.schedule;

public final class DeferralDrafts {
    private DeferralDrafts() {}

    /** Starts a deferral draft in status proposed. */
    public static DeferralDraft newDeferralDraft(String code, String title) {
        return new DeferralDraft(code, title, 0.0, 0, "", 0, "", false, "", 0.0, 0.0, DeferralDraftStatus.PROPOSED);
    }
}
