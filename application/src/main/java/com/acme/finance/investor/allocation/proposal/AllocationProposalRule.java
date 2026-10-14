package com.acme.finance.investor.allocation.proposal;

import java.util.List;

/** A rule a allocation proposal must pass. Check returns its problems, or none. */
public interface AllocationProposalRule {
    List<String> check(AllocationProposal item);
}
