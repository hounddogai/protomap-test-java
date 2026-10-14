package com.acme.finance.credit.rating.target;

/** One step of the rating draft calculation. */
public interface RatingDraftStep {
    String describe();

    double adjust(RatingDraft item, double value);
}
