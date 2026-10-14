package com.acme.finance.investor.distribution.claim;

import java.util.List;

/** A rule a distribution proposal must pass. Check returns its problems, or none. */
public interface DistributionProposalRule {
    List<String> check(DistributionProposal item);
}
