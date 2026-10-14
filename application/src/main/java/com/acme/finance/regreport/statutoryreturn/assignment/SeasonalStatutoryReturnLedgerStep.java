package com.acme.finance.regreport.statutoryreturn.assignment;

/** One step of the seasonal statutory return ledger calculation. */
public interface SeasonalStatutoryReturnLedgerStep {
    String describe();

    double adjust(SeasonalStatutoryReturnLedger item, double value);
}
