package com.acme.finance.closeops.journal.agreement;

/** One step of the regional journal policy calculation. */
public interface RegionalJournalPolicyModifier {
    String describe();

    double adjust(RegionalJournalPolicy item, double value);
}
