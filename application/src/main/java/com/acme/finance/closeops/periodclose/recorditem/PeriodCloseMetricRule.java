package com.acme.finance.closeops.periodclose.recorditem;

import java.util.List;

/** A rule a period close metric must pass. Check returns its problems, or none. */
public interface PeriodCloseMetricRule {
    List<String> check(PeriodCloseMetric item);
}
