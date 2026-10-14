package com.acme.finance.taxops.withholding.proposal;

import java.util.List;

/** A rule a withholding proposal must pass. Check returns its problems, or none. */
public interface WithholdingProposalRule {
    List<String> check(WithholdingProposal item);
}
