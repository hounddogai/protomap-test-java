package com.acme.finance.credit.creditline.proposal;

import java.util.List;

/** A rule a credit line proposal must pass. Check returns its problems, or none. */
public interface CreditLineProposalRule {
    List<String> check(CreditLineProposal item);
}
