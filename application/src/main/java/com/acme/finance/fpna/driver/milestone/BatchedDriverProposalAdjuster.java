package com.acme.finance.fpna.driver.milestone;

/** One step of the batched driver proposal calculation. */
public interface BatchedDriverProposalAdjuster {
    String describe();

    double adjust(BatchedDriverProposal item, double value);
}
