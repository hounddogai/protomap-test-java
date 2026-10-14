package com.acme.finance.fpna.variance.cycle;

/** One step of the regional variance allocation calculation. */
public interface RegionalVarianceAllocationModifier {
    String describe();

    double adjust(RegionalVarianceAllocation item, double value);
}
