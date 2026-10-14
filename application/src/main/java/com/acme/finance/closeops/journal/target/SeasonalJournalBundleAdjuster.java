package com.acme.finance.closeops.journal.target;

/** One step of the seasonal journal bundle calculation. */
public interface SeasonalJournalBundleAdjuster {
    String describe();

    double adjust(SeasonalJournalBundle item, double value);
}
