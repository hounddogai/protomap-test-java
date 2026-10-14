package com.acme.finance.closeops.journal.forecast;

/** One step of the rolling journal claim calculation. */
public interface RollingJournalClaimFactor {
    String describe();

    double adjust(RollingJournalClaim item, double value);
}
