package com.acme.finance.fpna.allocation.bundle;

/** One step of the seasonal allocation bundle calculation. */
public interface SeasonalAllocationBundleFactor {
    String describe();

    double adjust(SeasonalAllocationBundle item, double value);
}
