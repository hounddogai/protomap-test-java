package com.acme.finance.leasing.lease.rollup;

import java.util.List;

/** A rule a pending lease proposal must pass. Check returns its problems, or none. */
public interface PendingLeaseProposalRule {
    List<String> check(PendingLeaseProposal item);
}
