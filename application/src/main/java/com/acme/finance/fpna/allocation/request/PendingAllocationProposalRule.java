package com.acme.finance.fpna.allocation.request;

import java.util.List;

/** A rule a pending allocation proposal must pass. Check returns its problems, or none. */
public interface PendingAllocationProposalRule {
    List<String> check(PendingAllocationProposal item);
}
