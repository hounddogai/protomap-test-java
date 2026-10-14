package com.acme.finance.credit.creditline.segment;

/** One step of the credit line ledger calculation. */
public interface CreditLineLedgerFactor {
    String describe();

    double adjust(CreditLineLedger item, double value);
}
