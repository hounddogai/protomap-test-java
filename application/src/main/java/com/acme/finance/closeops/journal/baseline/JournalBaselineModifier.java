package com.acme.finance.closeops.journal.baseline;

/** One step of the journal baseline calculation. */
public interface JournalBaselineModifier {
    String describe();

    double adjust(JournalBaseline item, double value);
}
