package com.acme.finance.credit.rating.entry;

/** One step of the pending rating profile calculation. */
public interface PendingRatingProfileModifier {
    String describe();

    double adjust(PendingRatingProfile item, double value);
}
