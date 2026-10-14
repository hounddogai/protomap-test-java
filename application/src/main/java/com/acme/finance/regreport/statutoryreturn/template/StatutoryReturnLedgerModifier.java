package com.acme.finance.regreport.statutoryreturn.template;

/** One step of the statutory return ledger calculation. */
public interface StatutoryReturnLedgerModifier {
    String describe();

    double adjust(StatutoryReturnLedger item, double value);
}
