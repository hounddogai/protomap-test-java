package com.acme.finance.investor.distribution.proposal;

import java.util.List;

/** A rule a primary distribution proposal must pass. Check returns its problems, or none. */
public interface PrimaryDistributionProposalRule {
    List<String> check(PrimaryDistributionProposal item);
}
