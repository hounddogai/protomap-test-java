package com.acme.finance.closeops.periodclose.recorditem;

import java.util.List;

/** A rule a strict period close summary must pass. Check returns its problems, or none. */
public interface StrictPeriodCloseSummaryRule {
    List<String> check(StrictPeriodCloseSummary item);
}
