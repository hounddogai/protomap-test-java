package com.acme.finance.investor.commitment.allocation;

import java.util.List;

/** A rule a commitment group must pass. Check returns its problems, or none. */
public interface CommitmentGroupRule {
    List<String> check(CommitmentGroup item);
}
