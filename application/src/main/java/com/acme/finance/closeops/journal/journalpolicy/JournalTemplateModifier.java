package com.acme.finance.closeops.journal.journalpolicy;

/** One step of the journal template calculation. */
public interface JournalTemplateModifier {
    String describe();

    double adjust(JournalTemplate item, double value);
}
