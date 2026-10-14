package com.acme.finance.credit.exposure.manifest;

/** One step of the tiered exposure allocation calculation. */
public interface TieredExposureAllocationStep {
    String describe();

    double adjust(TieredExposureAllocation item, double value);
}
