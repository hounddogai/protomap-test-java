package com.acme.finance.taxops.withholding.ledger;

/** One step of the withholding ledger calculation. */
public interface WithholdingLedgerStep {
    String describe();

    double adjust(WithholdingLedger item, double value);
}
