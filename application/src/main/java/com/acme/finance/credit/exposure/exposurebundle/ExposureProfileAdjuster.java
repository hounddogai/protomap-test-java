package com.acme.finance.credit.exposure.exposurebundle;

/** One step of the exposure profile calculation. */
public interface ExposureProfileAdjuster {
    String describe();

    double adjust(ExposureProfile item, double value);
}
