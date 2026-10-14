package com.acme.finance.investor.commitment.mapping;

import java.util.List;

/** A rule a global commitment mapping must pass. Check returns its problems, or none. */
public interface GlobalCommitmentMappingRule {
    List<String> check(GlobalCommitmentMapping item);
}
