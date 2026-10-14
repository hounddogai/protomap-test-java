package com.acme.finance.closeops.periodclose.slot;

import java.util.List;

/** A rule a adaptive period close estimate must pass. Check returns its problems, or none. */
public interface AdaptivePeriodCloseEstimateRule {
    List<String> check(AdaptivePeriodCloseEstimate item);
}
