package com.acme.finance.investor.commitment.recorditem;

import java.util.List;

/** A rule a commitment profile must pass. Check returns its problems, or none. */
public interface CommitmentProfileRule {
    List<String> check(CommitmentProfile item);
}
