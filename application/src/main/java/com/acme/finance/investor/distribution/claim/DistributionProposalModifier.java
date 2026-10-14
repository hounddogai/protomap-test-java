package com.acme.finance.investor.distribution.claim;

/** One step of the distribution proposal calculation. */
public interface DistributionProposalModifier {
    String describe();

    double adjust(DistributionProposal item, double value);
}
