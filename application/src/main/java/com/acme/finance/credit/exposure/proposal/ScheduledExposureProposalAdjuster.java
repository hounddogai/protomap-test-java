package com.acme.finance.credit.exposure.proposal;

/** One step of the scheduled exposure proposal calculation. */
public interface ScheduledExposureProposalAdjuster {
    String describe();

    double adjust(ScheduledExposureProposal item, double value);
}
