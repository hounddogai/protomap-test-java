package com.acme.finance.credit.exposure.group;

/** One step of the exposure group calculation. */
public interface ExposureGroupAdjuster {
    String describe();

    double adjust(ExposureGroup item, double value);
}
