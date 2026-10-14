package com.acme.finance.investor.commitment.audit;

import java.util.List;

/** A rule a weighted commitment baseline must pass. Check returns its problems, or none. */
public interface WeightedCommitmentBaselineRule {
    List<String> check(WeightedCommitmentBaseline item);
}
