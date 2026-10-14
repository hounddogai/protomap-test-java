package com.acme.finance.credit.exposure.allocation;

/** One step of the adaptive exposure allocation calculation. */
public interface AdaptiveExposureAllocationFactor {
    String describe();

    double adjust(AdaptiveExposureAllocation item, double value);
}
