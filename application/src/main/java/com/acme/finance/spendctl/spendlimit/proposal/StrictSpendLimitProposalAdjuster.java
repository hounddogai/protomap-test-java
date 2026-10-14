package com.acme.finance.spendctl.spendlimit.proposal;

/** One step of the strict spend limit proposal calculation. */
public interface StrictSpendLimitProposalAdjuster {
    String describe();

    double adjust(StrictSpendLimitProposal item, double value);
}
