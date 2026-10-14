package com.acme.finance.closeops.elimination.draft;

import java.util.List;

/** A rule a capped elimination proposal must pass. Check returns its problems, or none. */
public interface CappedEliminationProposalRule {
    List<String> check(CappedEliminationProposal item);
}
