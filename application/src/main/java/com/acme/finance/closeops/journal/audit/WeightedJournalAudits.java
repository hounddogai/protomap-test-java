package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;

public final class WeightedJournalAudits {
    private WeightedJournalAudits() {}

    /** Starts a weighted journal audit in status planned. */
    public static WeightedJournalAudit newWeightedJournalAudit(String code, String title) {
        return new WeightedJournalAudit(
                code,
                title,
                0,
                new ArrayList<>(),
                false,
                0.0,
                0,
                0.0,
                0.0,
                0,
                0,
                WeightedJournalAuditStatus.PLANNED);
    }
}
