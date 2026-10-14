package com.acme.finance.closeops.journal.preference;

/** One step of the pending journal audit calculation. */
public interface PendingJournalAuditFactor {
    String describe();

    double adjust(PendingJournalAudit item, double value);
}
