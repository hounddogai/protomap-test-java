package com.acme.finance.investor.commitment.proposal;

import java.util.List;

/** A rule a adaptive commitment proposal must pass. Check returns its problems, or none. */
public interface AdaptiveCommitmentProposalRule {
    List<String> check(AdaptiveCommitmentProposal item);
}
