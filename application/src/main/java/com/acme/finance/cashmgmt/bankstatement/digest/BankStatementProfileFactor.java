package com.acme.finance.cashmgmt.bankstatement.digest;

/** One step of the bank statement profile calculation. */
public interface BankStatementProfileFactor {
    String describe();

    double adjust(BankStatementProfile item, double value);
}
