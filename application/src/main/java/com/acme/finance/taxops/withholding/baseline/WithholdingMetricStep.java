package com.acme.finance.taxops.withholding.baseline;

/** One step of the withholding metric calculation. */
public interface WithholdingMetricStep {
    String describe();

    double adjust(WithholdingMetric item, double value);
}
