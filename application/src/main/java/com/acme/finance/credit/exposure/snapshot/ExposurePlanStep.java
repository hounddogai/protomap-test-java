package com.acme.finance.credit.exposure.snapshot;

/** One step of the exposure plan calculation. */
public interface ExposurePlanStep {
    String describe();

    double adjust(ExposurePlan item, double value);
}
