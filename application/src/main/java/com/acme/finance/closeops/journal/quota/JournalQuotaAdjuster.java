package com.acme.finance.closeops.journal.quota;

/** One step of the journal quota calculation. */
public interface JournalQuotaAdjuster {
    String describe();

    double adjust(JournalQuota item, double value);
}
