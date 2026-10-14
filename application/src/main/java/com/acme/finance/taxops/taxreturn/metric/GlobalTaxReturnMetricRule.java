package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;

/** A rule a global tax return metric must pass. Check returns its problems, or none. */
public interface GlobalTaxReturnMetricRule {
    List<String> check(GlobalTaxReturnMetric item);
}
