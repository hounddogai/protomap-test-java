package com.acme.finance.closeops.journal.schedule;

public final class AdaptiveJournalAudits {
    private AdaptiveJournalAudits() {}

    /** Starts a adaptive journal audit in status created. */
    public static AdaptiveJournalAudit newAdaptiveJournalAudit(String code, String label) {
        return new AdaptiveJournalAudit(code, label, 0.0, "", "", "", false, 0.0, AdaptiveJournalAuditStatus.CREATED);
    }
}
