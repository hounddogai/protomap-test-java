package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.List;

/** A rule a spend limit metric must pass. Check returns its problems, or none. */
public interface SpendLimitMetricRule {
    List<String> check(SpendLimitMetric item);
}
