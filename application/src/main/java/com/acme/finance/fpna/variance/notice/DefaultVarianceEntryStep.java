package com.acme.finance.fpna.variance.notice;

/** One step of the default variance entry calculation. */
public interface DefaultVarianceEntryStep {
    String describe();

    double adjust(DefaultVarianceEntry item, double value);
}
