package com.acme.finance.cashmgmt.bankstatement.audit;

/** One step of the batched bank statement metric calculation. */
public interface BatchedBankStatementMetricAdjuster {
    String describe();

    double adjust(BatchedBankStatementMetric item, double value);
}
