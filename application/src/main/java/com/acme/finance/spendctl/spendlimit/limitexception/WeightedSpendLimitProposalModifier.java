package com.acme.finance.spendctl.spendlimit.limitexception;

/** One step of the weighted spend limit proposal calculation. */
public interface WeightedSpendLimitProposalModifier {
    String describe();

    double adjust(WeightedSpendLimitProposal item, double value);
}
