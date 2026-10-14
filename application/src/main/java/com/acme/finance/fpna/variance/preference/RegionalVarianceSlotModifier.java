package com.acme.finance.fpna.variance.preference;

/** One step of the regional variance slot calculation. */
public interface RegionalVarianceSlotModifier {
    String describe();

    double adjust(RegionalVarianceSlot item, double value);
}
