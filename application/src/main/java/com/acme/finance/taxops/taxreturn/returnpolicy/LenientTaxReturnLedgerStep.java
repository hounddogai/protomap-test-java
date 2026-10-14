package com.acme.finance.taxops.taxreturn.returnpolicy;

/** One step of the lenient tax return ledger calculation. */
public interface LenientTaxReturnLedgerStep {
    String describe();

    double adjust(LenientTaxReturnLedger item, double value);
}
