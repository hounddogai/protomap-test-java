package com.acme.finance.credit.exposure.allocation;

/** One step of the exposure exception calculation. */
public interface ExposureExceptionFactor {
    String describe();

    double adjust(ExposureException item, double value);
}
