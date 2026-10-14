package com.acme.finance.closeops.accrual.draft;

import java.util.List;

/** A rule a accrual metric must pass. Check returns its problems, or none. */
public interface AccrualMetricRule {
    List<String> check(AccrualMetric item);
}
