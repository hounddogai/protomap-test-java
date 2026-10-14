package com.acme.finance.investor.commitment.baseline;

import java.util.List;

/** A rule a commitment baseline must pass. Check returns its problems, or none. */
public interface CommitmentBaselineRule {
    List<String> check(CommitmentBaseline item);
}
