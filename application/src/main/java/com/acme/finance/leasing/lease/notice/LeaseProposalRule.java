package com.acme.finance.leasing.lease.notice;

import java.util.List;

/** A rule a lease proposal must pass. Check returns its problems, or none. */
public interface LeaseProposalRule {
    List<String> check(LeaseProposal item);
}
