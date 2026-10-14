package com.acme.finance.regreport.filing.checkpoint;

import java.util.List;

/** A rule a filing proposal must pass. Check returns its problems, or none. */
public interface FilingProposalRule {
    List<String> check(FilingProposal item);
}
