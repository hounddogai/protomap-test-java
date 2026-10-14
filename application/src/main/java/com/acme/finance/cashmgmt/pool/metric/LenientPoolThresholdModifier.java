package com.acme.finance.cashmgmt.pool.metric;

/** One step of the lenient pool threshold calculation. */
public interface LenientPoolThresholdModifier {
    String describe();

    double adjust(LenientPoolThreshold item, double value);
}
