package com.acme.finance.investor.allocation.allocationvariance;

/** One step of the primary allocation variance calculation. */
public interface PrimaryAllocationVarianceAdjuster {
    String describe();

    double adjust(PrimaryAllocationVariance item, double value);
}
