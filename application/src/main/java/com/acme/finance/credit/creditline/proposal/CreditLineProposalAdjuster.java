package com.acme.finance.credit.creditline.proposal;

/** One step of the credit line proposal calculation. */
public interface CreditLineProposalAdjuster {
    String describe();

    double adjust(CreditLineProposal item, double value);
}
