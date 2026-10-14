package com.acme.finance.investor.distribution.profile;

/** One step of the capped distribution proposal calculation. */
public interface CappedDistributionProposalAdjuster {
    String describe();

    double adjust(CappedDistributionProposal item, double value);
}
