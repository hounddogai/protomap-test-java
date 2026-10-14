package com.acme.finance.credit.limitbreach.estimate;

/** One step of the limit breach proposal calculation. */
public interface LimitBreachProposalFactor {
    String describe();

    double adjust(LimitBreachProposal item, double value);
}
