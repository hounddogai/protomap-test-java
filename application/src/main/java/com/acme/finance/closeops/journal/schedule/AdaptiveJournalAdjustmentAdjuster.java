package com.acme.finance.closeops.journal.schedule;

/** One step of the adaptive journal adjustment calculation. */
public interface AdaptiveJournalAdjustmentAdjuster {
    String describe();

    double adjust(AdaptiveJournalAdjustment item, double value);
}
