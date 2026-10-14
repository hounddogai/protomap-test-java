package com.acme.finance.credit.exposure.policy;

/** One step of the weighted exposure template calculation. */
public interface WeightedExposureTemplateFactor {
    String describe();

    double adjust(WeightedExposureTemplate item, double value);
}
