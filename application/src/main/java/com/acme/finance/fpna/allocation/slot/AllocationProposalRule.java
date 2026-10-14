package com.acme.finance.fpna.allocation.slot;

import java.util.List;

/** A rule a allocation proposal must pass. Check returns its problems, or none. */
public interface AllocationProposalRule {
    List<String> check(AllocationProposal item);
}
