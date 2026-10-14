package com.acme.finance.investor.commitment.forecast;

import java.util.List;

/** A rule a commitment threshold must pass. Check returns its problems, or none. */
public interface CommitmentThresholdRule {
    List<String> check(CommitmentThreshold item);
}
