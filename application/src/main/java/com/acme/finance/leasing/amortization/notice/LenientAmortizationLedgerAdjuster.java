package com.acme.finance.leasing.amortization.notice;

/** One step of the lenient amortization ledger calculation. */
public interface LenientAmortizationLedgerAdjuster {
    String describe();

    double adjust(LenientAmortizationLedger item, double value);
}
