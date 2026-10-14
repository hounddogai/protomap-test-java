package com.acme.finance.investor.commitment.proposal;

import java.util.List;

/** A rule a pending commitment window must pass. Check returns its problems, or none. */
public interface PendingCommitmentWindowRule {
    List<String> check(PendingCommitmentWindow item);
}
