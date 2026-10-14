package com.acme.finance.investor.fund.ledger;

/** One step of the fund ledger calculation. */
public interface FundLedgerModifier {
    String describe();

    double adjust(FundLedger item, double value);
}
