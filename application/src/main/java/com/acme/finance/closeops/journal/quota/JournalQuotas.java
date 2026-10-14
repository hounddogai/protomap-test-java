package com.acme.finance.closeops.journal.quota;

public final class JournalQuotas {
    private JournalQuotas() {}

    /** Starts a journal quota in status created. */
    public static JournalQuota newJournalQuota(String code, String label) {
        return new JournalQuota(code, label, 0.0, "", "", 0.0, 0.0, "", "", 0, JournalQuotaStatus.CREATED);
    }
}
