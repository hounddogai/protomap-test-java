package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;

/** A rule a policy breach proposal must pass. Check returns its problems, or none. */
public interface PolicyBreachProposalRule {
    List<String> check(PolicyBreachProposal item);
}
