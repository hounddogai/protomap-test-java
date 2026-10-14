package com.acme.finance.cashmgmt.bankstatement.variance;

/** One step of the bank statement variance calculation. */
public interface BankStatementVarianceStep {
    String describe();

    double adjust(BankStatementVariance item, double value);
}
