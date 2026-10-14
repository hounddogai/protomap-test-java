package com.acme.finance.investor.commitment.audit;

import java.util.List;

/** A rule a commitment claim must pass. Check returns its problems, or none. */
public interface CommitmentClaimRule {
    List<String> check(CommitmentClaim item);
}
