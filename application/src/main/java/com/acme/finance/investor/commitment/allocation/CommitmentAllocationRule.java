package com.acme.finance.investor.commitment.allocation;

import java.util.List;

/** A rule a commitment allocation must pass. Check returns its problems, or none. */
public interface CommitmentAllocationRule {
    List<String> check(CommitmentAllocation item);
}
