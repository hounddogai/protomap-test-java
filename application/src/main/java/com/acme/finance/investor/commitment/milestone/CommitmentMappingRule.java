package com.acme.finance.investor.commitment.milestone;

import java.util.List;

/** A rule a commitment mapping must pass. Check returns its problems, or none. */
public interface CommitmentMappingRule {
    List<String> check(CommitmentMapping item);
}
