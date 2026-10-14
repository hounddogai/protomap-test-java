package com.acme.finance.taxops.nexus.proposal;

import java.util.List;

/** A rule a nexus proposal must pass. Check returns its problems, or none. */
public interface NexusProposalRule {
    List<String> check(NexusProposal item);
}
