package com.acme.finance.regreport.filing.ledger;

/** One step of the manual filing metric calculation. */
public interface ManualFilingMetricModifier {
    String describe();

    double adjust(ManualFilingMetric item, double value);
}
