package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** One step of the bank statement metric calculation. */
public interface BankStatementMetricFactor {
    String describe();

    double adjust(BankStatementMetric item, double value);
}
