package com.acme.finance.closeops.journal.metric;

/** One step of the journal audit calculation. */
public interface JournalAuditStep {
    String describe();

    double adjust(JournalAudit item, double value);
}
