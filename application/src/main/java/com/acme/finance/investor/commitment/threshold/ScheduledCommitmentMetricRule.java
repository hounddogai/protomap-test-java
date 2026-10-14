package com.acme.finance.investor.commitment.threshold;

import java.util.List;

/** A rule a scheduled commitment metric must pass. Check returns its problems, or none. */
public interface ScheduledCommitmentMetricRule {
    List<String> check(ScheduledCommitmentMetric item);
}
