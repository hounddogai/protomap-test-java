package com.acme.finance.investor.commitment.target;

import java.util.List;

/** A rule a scheduled commitment threshold must pass. Check returns its problems, or none. */
public interface ScheduledCommitmentThresholdRule {
    List<String> check(ScheduledCommitmentThreshold item);
}
