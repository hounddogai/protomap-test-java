package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.List;

/** A rule a weighted period close estimate must pass. Check returns its problems, or none. */
public interface WeightedPeriodCloseEstimateRule {
    List<String> check(WeightedPeriodCloseEstimate item);
}
