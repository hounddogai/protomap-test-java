package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;

public final class AdaptiveJournalQuotas {
    private AdaptiveJournalQuotas() {}

    /** Starts a adaptive journal quota in status draft. */
    public static AdaptiveJournalQuota newAdaptiveJournalQuota(String code, String label) {
        return new AdaptiveJournalQuota(
                code,
                label,
                "",
                0.0,
                0.0,
                0,
                new ArrayList<>(),
                AdaptiveJournalQuotaStatus.DRAFT);
    }
}
