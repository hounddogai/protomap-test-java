package com.acme.finance.fpna.driver.rule;

/** One step of the strict driver ledger calculation. */
public interface StrictDriverLedgerStep {
    String describe();

    double adjust(StrictDriverLedger item, double value);
}
