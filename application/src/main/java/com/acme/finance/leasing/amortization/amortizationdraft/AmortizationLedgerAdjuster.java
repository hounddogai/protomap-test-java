package com.acme.finance.leasing.amortization.amortizationdraft;

/** One step of the amortization ledger calculation. */
public interface AmortizationLedgerAdjuster {
    String describe();

    double adjust(AmortizationLedger item, double value);
}
