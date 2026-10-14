package com.acme.finance.credit.rating.window;

/** One step of the primary rating window calculation. */
public interface PrimaryRatingWindowModifier {
    String describe();

    double adjust(PrimaryRatingWindow item, double value);
}
