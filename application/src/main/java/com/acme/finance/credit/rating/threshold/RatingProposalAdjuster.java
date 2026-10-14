package com.acme.finance.credit.rating.threshold;

/** One step of the rating proposal calculation. */
public interface RatingProposalAdjuster {
    String describe();

    double adjust(RatingProposal item, double value);
}
