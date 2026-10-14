package com.acme.finance.closeops.journal.preference;

/** One step of the journal assignment calculation. */
public interface JournalAssignmentModifier {
    String describe();

    double adjust(JournalAssignment item, double value);
}
