package com.acme.finance.closeops.periodclose.summary;

import java.util.List;

/** A rule a period close summary must pass. Check returns its problems, or none. */
public interface PeriodCloseSummaryRule {
    List<String> check(PeriodCloseSummary item);
}
