package com.acme.finance.credit.exposure.allocation;

/** One step of the exposure bundle calculation. */
public interface ExposureBundleModifier {
    String describe();

    double adjust(ExposureBundle item, double value);
}
