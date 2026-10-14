package com.acme.finance.spendctl.policybreach.ledger;

/** One step of the policy breach ledger calculation. */
public interface PolicyBreachLedgerStep {
    String describe();

    double adjust(PolicyBreachLedger item, double value);
}
