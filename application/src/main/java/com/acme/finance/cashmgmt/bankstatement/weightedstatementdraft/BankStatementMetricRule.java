package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;

/** A rule a bank statement metric must pass. Check returns its problems, or none. */
public interface BankStatementMetricRule {
    List<String> check(BankStatementMetric item);
}
