package com.acme.finance.closeops.journal.journalpolicy;

/** One step of the journal manifest calculation. */
public interface JournalManifestFactor {
    String describe();

    double adjust(JournalManifest item, double value);
}
