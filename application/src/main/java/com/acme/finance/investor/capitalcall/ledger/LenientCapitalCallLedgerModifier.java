package com.acme.finance.investor.capitalcall.ledger;

/** One step of the lenient capital call ledger calculation. */
public interface LenientCapitalCallLedgerModifier {
    String describe();

    double adjust(LenientCapitalCallLedger item, double value);
}
