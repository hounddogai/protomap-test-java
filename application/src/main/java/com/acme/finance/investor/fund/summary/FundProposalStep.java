package com.acme.finance.investor.fund.summary;

/** One step of the fund proposal calculation. */
public interface FundProposalStep {
    String describe();

    double adjust(FundProposal item, double value);
}
