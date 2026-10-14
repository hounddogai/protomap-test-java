package com.acme.finance.closeops.journal.audit;

/** One step of the weighted journal audit calculation. */
public interface WeightedJournalAuditStep {
    String describe();

    double adjust(WeightedJournalAudit item, double value);
}
