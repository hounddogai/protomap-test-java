package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.List;

/** A rule a statutory return proposal must pass. Check returns its problems, or none. */
public interface StatutoryReturnProposalRule {
    List<String> check(StatutoryReturnProposal item);
}
