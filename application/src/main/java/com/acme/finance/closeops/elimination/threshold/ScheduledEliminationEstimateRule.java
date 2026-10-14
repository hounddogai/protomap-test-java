package com.acme.finance.closeops.elimination.threshold;

import java.util.List;

/** A rule a scheduled elimination estimate must pass. Check returns its problems, or none. */
public interface ScheduledEliminationEstimateRule {
    List<String> check(ScheduledEliminationEstimate item);
}
