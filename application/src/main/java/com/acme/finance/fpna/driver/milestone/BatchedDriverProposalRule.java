package com.acme.finance.fpna.driver.milestone;

import java.util.List;

/** A rule a batched driver proposal must pass. Check returns its problems, or none. */
public interface BatchedDriverProposalRule {
    List<String> check(BatchedDriverProposal item);
}
