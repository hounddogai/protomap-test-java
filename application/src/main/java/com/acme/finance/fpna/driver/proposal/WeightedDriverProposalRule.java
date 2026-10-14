package com.acme.finance.fpna.driver.proposal;

import java.util.List;

/** A rule a weighted driver proposal must pass. Check returns its problems, or none. */
public interface WeightedDriverProposalRule {
    List<String> check(WeightedDriverProposal item);
}
