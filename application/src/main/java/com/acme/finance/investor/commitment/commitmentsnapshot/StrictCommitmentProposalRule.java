package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.List;

/** A rule a strict commitment proposal must pass. Check returns its problems, or none. */
public interface StrictCommitmentProposalRule {
    List<String> check(StrictCommitmentProposal item);
}
