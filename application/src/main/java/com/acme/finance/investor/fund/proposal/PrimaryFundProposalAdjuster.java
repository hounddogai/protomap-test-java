package com.acme.finance.investor.fund.proposal;

/** One step of the primary fund proposal calculation. */
public interface PrimaryFundProposalAdjuster {
    String describe();

    double adjust(PrimaryFundProposal item, double value);
}
