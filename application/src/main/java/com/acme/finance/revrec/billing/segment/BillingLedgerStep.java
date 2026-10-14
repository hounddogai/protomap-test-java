package com.acme.finance.revrec.billing.segment;

/** One step of the billing ledger calculation. */
public interface BillingLedgerStep {
    String describe();

    double adjust(BillingLedger item, double value);
}
