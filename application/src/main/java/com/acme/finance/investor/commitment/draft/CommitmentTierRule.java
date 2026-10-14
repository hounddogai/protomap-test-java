package com.acme.finance.investor.commitment.draft;

import java.util.List;

/** A rule a commitment tier must pass. Check returns its problems, or none. */
public interface CommitmentTierRule {
    List<String> check(CommitmentTier item);
}
