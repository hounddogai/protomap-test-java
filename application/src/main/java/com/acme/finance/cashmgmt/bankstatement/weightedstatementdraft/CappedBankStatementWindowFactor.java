package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** One step of the capped bank statement window calculation. */
public interface CappedBankStatementWindowFactor {
    String describe();

    double adjust(CappedBankStatementWindow item, double value);
}
