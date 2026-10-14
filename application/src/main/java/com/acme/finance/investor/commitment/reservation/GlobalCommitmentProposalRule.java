package com.acme.finance.investor.commitment.reservation;

import java.util.List;

/** A rule a global commitment proposal must pass. Check returns its problems, or none. */
public interface GlobalCommitmentProposalRule {
    List<String> check(GlobalCommitmentProposal item);
}
