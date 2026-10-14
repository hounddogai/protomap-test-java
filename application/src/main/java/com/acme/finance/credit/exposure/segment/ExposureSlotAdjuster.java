package com.acme.finance.credit.exposure.segment;

/** One step of the exposure slot calculation. */
public interface ExposureSlotAdjuster {
    String describe();

    double adjust(ExposureSlot item, double value);
}
