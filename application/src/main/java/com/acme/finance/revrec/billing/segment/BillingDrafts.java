package com.acme.finance.revrec.billing.segment;

import java.util.HashMap;

public final class BillingDrafts {
    private BillingDrafts() {}

    /** Starts a billing draft in status draft. */
    public static BillingDraft newBillingDraft(String code, String label) {
        return new BillingDraft(
                code,
                label,
                0.0,
                "",
                new HashMap<>(),
                "",
                "",
                "",
                0,
                "",
                0.0,
                BillingDraftStatus.DRAFT);
    }
}
