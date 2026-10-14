package com.acme.finance.spendctl.spendlimit.budget;

import java.util.List;

/** A rule a scheduled spend limit metric must pass. Check returns its problems, or none. */
public interface ScheduledSpendLimitMetricRule {
    List<String> check(ScheduledSpendLimitMetric item);
}
