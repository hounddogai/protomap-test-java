package com.acme.finance.cashmgmt.bankstatement.snapshot;

/** One step of the bank statement exception calculation. */
public interface BankStatementExceptionFactor {
    String describe();

    double adjust(BankStatementException item, double value);
}
