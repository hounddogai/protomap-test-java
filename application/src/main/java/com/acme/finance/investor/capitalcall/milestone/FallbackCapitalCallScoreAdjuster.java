package com.acme.finance.investor.capitalcall.milestone;

/** One step of the fallback capital call score calculation. */
public interface FallbackCapitalCallScoreAdjuster {
    String describe();

    double adjust(FallbackCapitalCallScore item, double value);
}
