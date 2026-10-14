package com.acme.finance.closeops.periodclose.estimate;

import java.util.List;

/** A rule a period close estimate must pass. Check returns its problems, or none. */
public interface PeriodCloseEstimateRule {
    List<String> check(PeriodCloseEstimate item);
}
