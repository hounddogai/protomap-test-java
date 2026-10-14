package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** One step of the bank statement snapshot calculation. */
public interface BankStatementSnapshotModifier {
    String describe();

    double adjust(BankStatementSnapshot item, double value);
}
