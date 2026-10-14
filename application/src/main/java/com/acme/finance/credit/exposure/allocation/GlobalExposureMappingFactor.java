package com.acme.finance.credit.exposure.allocation;

/** One step of the global exposure mapping calculation. */
public interface GlobalExposureMappingFactor {
    String describe();

    double adjust(GlobalExposureMapping item, double value);
}
