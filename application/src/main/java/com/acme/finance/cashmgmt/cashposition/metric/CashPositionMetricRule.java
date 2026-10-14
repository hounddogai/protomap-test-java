package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.List;

/** A rule a cash position metric must pass. Check returns its problems, or none. */
public interface CashPositionMetricRule {
    List<String> check(CashPositionMetric item);
}
