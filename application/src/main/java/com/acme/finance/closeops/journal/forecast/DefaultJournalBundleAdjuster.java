package com.acme.finance.closeops.journal.forecast;

/** One step of the default journal bundle calculation. */
public interface DefaultJournalBundleAdjuster {
    String describe();

    double adjust(DefaultJournalBundle item, double value);
}
