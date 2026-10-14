package com.acme.finance.investor.distribution.proposal;

/** One step of the primary distribution proposal calculation. */
public interface PrimaryDistributionProposalModifier {
    String describe();

    double adjust(PrimaryDistributionProposal item, double value);
}
