package com.acme.finance.cashmgmt.bankstatement.overrideitem;

/** One step of the bank statement baseline calculation. */
public interface BankStatementBaselineModifier {
    String describe();

    double adjust(BankStatementBaseline item, double value);
}
