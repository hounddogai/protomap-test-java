package com.acme.finance.cashmgmt.bankstatement.batch;

/** One step of the bank statement batch calculation. */
public interface BankStatementBatchModifier {
    String describe();

    double adjust(BankStatementBatch item, double value);
}
