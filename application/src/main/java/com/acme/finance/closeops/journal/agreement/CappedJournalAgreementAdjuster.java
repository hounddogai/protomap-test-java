package com.acme.finance.closeops.journal.agreement;

/** One step of the capped journal agreement calculation. */
public interface CappedJournalAgreementAdjuster {
    String describe();

    double adjust(CappedJournalAgreement item, double value);
}
