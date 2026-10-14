package com.acme.finance.spendctl.spendlimit.window;

/** One step of the spend limit proposal calculation. */
public interface SpendLimitProposalAdjuster {
    String describe();

    double adjust(SpendLimitProposal item, double value);
}
