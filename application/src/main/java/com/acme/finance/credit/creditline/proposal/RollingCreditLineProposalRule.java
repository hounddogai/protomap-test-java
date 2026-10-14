package com.acme.finance.credit.creditline.proposal;

import java.util.List;

/** A rule a rolling credit line proposal must pass. Check returns its problems, or none. */
public interface RollingCreditLineProposalRule {
    List<String> check(RollingCreditLineProposal item);
}
