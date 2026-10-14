package com.acme.finance.credit.exposure.overrideitem;

/** One step of the exposure template calculation. */
public interface ExposureTemplateAdjuster {
    String describe();

    double adjust(ExposureTemplate item, double value);
}
