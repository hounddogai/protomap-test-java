package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.List;

/** A rule a pending distribution proposal must pass. Check returns its problems, or none. */
public interface PendingDistributionProposalRule {
    List<String> check(PendingDistributionProposal item);
}
