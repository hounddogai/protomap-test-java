package com.acme.finance.investor.commitment.threshold;

import java.util.List;

/** A rule a default commitment threshold must pass. Check returns its problems, or none. */
public interface DefaultCommitmentThresholdRule {
    List<String> check(DefaultCommitmentThreshold item);
}
