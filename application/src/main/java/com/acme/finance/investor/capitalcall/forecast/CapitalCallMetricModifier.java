package com.acme.finance.investor.capitalcall.forecast;

/** One step of the capital call metric calculation. */
public interface CapitalCallMetricModifier {
    String describe();

    double adjust(CapitalCallMetric item, double value);
}
