package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.List;

/** A rule a global bank statement metric must pass. Check returns its problems, or none. */
public interface GlobalBankStatementMetricRule {
    List<String> check(GlobalBankStatementMetric item);
}
