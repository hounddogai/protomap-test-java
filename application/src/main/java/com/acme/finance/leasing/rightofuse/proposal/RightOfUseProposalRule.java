package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;

/** A rule a right of use proposal must pass. Check returns its problems, or none. */
public interface RightOfUseProposalRule {
    List<String> check(RightOfUseProposal item);
}
