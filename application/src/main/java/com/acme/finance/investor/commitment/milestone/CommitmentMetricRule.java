package com.acme.finance.investor.commitment.milestone;

import java.util.List;

/** A rule a commitment metric must pass. Check returns its problems, or none. */
public interface CommitmentMetricRule {
    List<String> check(CommitmentMetric item);
}
