package com.acme.finance.fpna.variance.metric;

/** One step of the variance allocation calculation. */
public interface VarianceAllocationModifier {
    String describe();

    double adjust(VarianceAllocation item, double value);
}
