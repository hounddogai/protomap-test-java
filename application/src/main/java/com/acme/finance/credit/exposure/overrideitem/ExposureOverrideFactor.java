package com.acme.finance.credit.exposure.overrideitem;

/** One step of the exposure override calculation. */
public interface ExposureOverrideFactor {
    String describe();

    double adjust(ExposureOverride item, double value);
}
