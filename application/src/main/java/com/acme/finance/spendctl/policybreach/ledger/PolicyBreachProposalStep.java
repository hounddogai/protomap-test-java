package com.acme.finance.spendctl.policybreach.ledger;

/** One step of the policy breach proposal calculation. */
public interface PolicyBreachProposalStep {
    String describe();

    double adjust(PolicyBreachProposal item, double value);
}
