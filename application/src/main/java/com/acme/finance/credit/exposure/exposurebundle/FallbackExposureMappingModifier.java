package com.acme.finance.credit.exposure.exposurebundle;

/** One step of the fallback exposure mapping calculation. */
public interface FallbackExposureMappingModifier {
    String describe();

    double adjust(FallbackExposureMapping item, double value);
}
