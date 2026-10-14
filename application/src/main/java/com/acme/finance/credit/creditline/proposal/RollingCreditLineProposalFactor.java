package com.acme.finance.credit.creditline.proposal;

/** One step of the rolling credit line proposal calculation. */
public interface RollingCreditLineProposalFactor {
    String describe();

    double adjust(RollingCreditLineProposal item, double value);
}
