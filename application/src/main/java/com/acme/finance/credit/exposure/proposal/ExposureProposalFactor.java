package com.acme.finance.credit.exposure.proposal;

/** One step of the exposure proposal calculation. */
public interface ExposureProposalFactor {
    String describe();

    double adjust(ExposureProposal item, double value);
}
