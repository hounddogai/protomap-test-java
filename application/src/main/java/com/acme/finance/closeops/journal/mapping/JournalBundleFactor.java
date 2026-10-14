package com.acme.finance.closeops.journal.mapping;

/** One step of the journal bundle calculation. */
public interface JournalBundleFactor {
    String describe();

    double adjust(JournalBundle item, double value);
}
