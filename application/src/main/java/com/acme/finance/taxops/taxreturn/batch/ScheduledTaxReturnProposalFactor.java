package com.acme.finance.taxops.taxreturn.batch;

/** One step of the scheduled tax return proposal calculation. */
public interface ScheduledTaxReturnProposalFactor {
    String describe();

    double adjust(ScheduledTaxReturnProposal item, double value);
}
