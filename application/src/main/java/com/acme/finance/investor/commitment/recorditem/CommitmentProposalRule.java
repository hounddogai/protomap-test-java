package com.acme.finance.investor.commitment.recorditem;

import java.util.List;

/** A rule a commitment proposal must pass. Check returns its problems, or none. */
public interface CommitmentProposalRule {
    List<String> check(CommitmentProposal item);
}
