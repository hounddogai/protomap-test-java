package com.acme.finance.credit.limitbreach.metric;

import java.util.List;

/** A rule a limit breach metric must pass. Check returns its problems, or none. */
public interface LimitBreachMetricRule {
    List<String> check(LimitBreachMetric item);
}
