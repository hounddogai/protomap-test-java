package com.acme.finance.spendctl.spendlimit.budget;

import java.util.List;

/** A rule a global spend limit metric must pass. Check returns its problems, or none. */
public interface GlobalSpendLimitMetricRule {
    List<String> check(GlobalSpendLimitMetric item);
}
