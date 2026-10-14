package com.acme.finance.fpna.driver.proposal;

/** One step of the weighted driver proposal calculation. */
public interface WeightedDriverProposalFactor {
    String describe();

    double adjust(WeightedDriverProposal item, double value);
}
