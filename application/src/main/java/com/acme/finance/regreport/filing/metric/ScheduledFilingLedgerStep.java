package com.acme.finance.regreport.filing.metric;

/** One step of the scheduled filing ledger calculation. */
public interface ScheduledFilingLedgerStep {
    String describe();

    double adjust(ScheduledFilingLedger item, double value);
}
