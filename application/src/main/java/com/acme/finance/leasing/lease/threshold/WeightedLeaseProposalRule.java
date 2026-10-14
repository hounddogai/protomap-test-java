package com.acme.finance.leasing.lease.threshold;

import java.util.List;

/** A rule a weighted lease proposal must pass. Check returns its problems, or none. */
public interface WeightedLeaseProposalRule {
    List<String> check(WeightedLeaseProposal item);
}
