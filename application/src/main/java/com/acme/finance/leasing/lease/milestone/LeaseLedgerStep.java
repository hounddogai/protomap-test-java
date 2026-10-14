package com.acme.finance.leasing.lease.milestone;

/** One step of the lease ledger calculation. */
public interface LeaseLedgerStep {
    String describe();

    double adjust(LeaseLedger item, double value);
}
