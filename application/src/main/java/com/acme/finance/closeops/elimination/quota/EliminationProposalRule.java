package com.acme.finance.closeops.elimination.quota;

import java.util.List;

/** A rule a elimination proposal must pass. Check returns its problems, or none. */
public interface EliminationProposalRule {
    List<String> check(EliminationProposal item);
}
