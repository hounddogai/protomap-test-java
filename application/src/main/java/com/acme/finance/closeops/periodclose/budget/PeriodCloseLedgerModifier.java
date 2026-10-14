package com.acme.finance.closeops.periodclose.budget;

/** One step of the period close ledger calculation. */
public interface PeriodCloseLedgerModifier {
    String describe();

    double adjust(PeriodCloseLedger item, double value);
}
