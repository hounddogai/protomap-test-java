package com.acme.finance.closeops.journal.threshold;

/** One step of the pending journal baseline calculation. */
public interface PendingJournalBaselineModifier {
    String describe();

    double adjust(PendingJournalBaseline item, double value);
}
