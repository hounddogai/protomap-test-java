package com.acme.finance.investor.commitment.score;

import java.util.List;

/** A rule a capped commitment mapping must pass. Check returns its problems, or none. */
public interface CappedCommitmentMappingRule {
    List<String> check(CappedCommitmentMapping item);
}
