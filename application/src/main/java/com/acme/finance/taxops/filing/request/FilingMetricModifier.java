package com.acme.finance.taxops.filing.request;

/** One step of the filing metric calculation. */
public interface FilingMetricModifier {
    String describe();

    double adjust(FilingMetric item, double value);
}
