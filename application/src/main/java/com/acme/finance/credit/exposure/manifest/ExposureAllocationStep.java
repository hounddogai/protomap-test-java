package com.acme.finance.credit.exposure.manifest;

/** One step of the exposure allocation calculation. */
public interface ExposureAllocationStep {
    String describe();

    double adjust(ExposureAllocation item, double value);
}
