package com.acme.finance.cashmgmt.bankstatement.variance;

/** One step of the bank statement rule calculation. */
public interface BankStatementRuleFactor {
    String describe();

    double adjust(BankStatementRule item, double value);
}
