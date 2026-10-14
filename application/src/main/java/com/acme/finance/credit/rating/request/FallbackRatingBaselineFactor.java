package com.acme.finance.credit.rating.request;

/** One step of the fallback rating baseline calculation. */
public interface FallbackRatingBaselineFactor {
    String describe();

    double adjust(FallbackRatingBaseline item, double value);
}
