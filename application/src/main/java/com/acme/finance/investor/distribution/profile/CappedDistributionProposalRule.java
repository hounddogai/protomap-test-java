package com.acme.finance.investor.distribution.profile;

import java.util.List;

/** A rule a capped distribution proposal must pass. Check returns its problems, or none. */
public interface CappedDistributionProposalRule {
    List<String> check(CappedDistributionProposal item);
}
