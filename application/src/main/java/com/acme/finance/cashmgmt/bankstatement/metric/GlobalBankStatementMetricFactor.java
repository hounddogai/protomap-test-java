package com.acme.finance.cashmgmt.bankstatement.metric;

/** One step of the global bank statement metric calculation. */
public interface GlobalBankStatementMetricFactor {
    String describe();

    double adjust(GlobalBankStatementMetric item, double value);
}
