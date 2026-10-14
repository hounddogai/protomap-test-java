package com.acme.finance.revrec.standaloneprice.ledger;

/** One step of the standalone price ledger calculation. */
public interface StandalonePriceLedgerStep {
    String describe();

    double adjust(StandalonePriceLedger item, double value);
}
