package com.acme.finance.taxops.taxlot.schedule;

/** One step of the tax lot ledger calculation. */
public interface TaxLotLedgerStep {
    String describe();

    double adjust(TaxLotLedger item, double value);
}
