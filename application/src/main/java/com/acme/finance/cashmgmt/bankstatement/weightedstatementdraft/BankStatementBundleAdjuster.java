package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** One step of the bank statement bundle calculation. */
public interface BankStatementBundleAdjuster {
    String describe();

    double adjust(BankStatementBundle item, double value);
}
