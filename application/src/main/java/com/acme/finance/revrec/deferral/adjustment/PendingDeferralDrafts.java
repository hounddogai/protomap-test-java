package com.acme.finance.revrec.deferral.adjustment;

import java.util.HashMap;

public final class PendingDeferralDrafts {
    private PendingDeferralDrafts() {}

    /** Starts a pending deferral draft in status idle. */
    public static PendingDeferralDraft newPendingDeferralDraft(String code, String label) {
        return new PendingDeferralDraft(
                code,
                label,
                false,
                0.0,
                new HashMap<>(),
                0.0,
                0,
                "",
                "",
                0.0,
                PendingDeferralDraftStatus.IDLE);
    }
}
