package com.acme.finance.cashmgmt.bankstatement.rollup;

/** One step of the bank statement rollup calculation. */
public interface BankStatementRollupModifier {
    String describe();

    double adjust(BankStatementRollup item, double value);
}
