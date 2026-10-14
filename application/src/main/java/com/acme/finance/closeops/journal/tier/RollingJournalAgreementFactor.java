package com.acme.finance.closeops.journal.tier;

/** One step of the rolling journal agreement calculation. */
public interface RollingJournalAgreementFactor {
    String describe();

    double adjust(RollingJournalAgreement item, double value);
}
