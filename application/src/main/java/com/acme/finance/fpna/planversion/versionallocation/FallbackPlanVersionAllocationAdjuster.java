package com.acme.finance.fpna.planversion.versionallocation;

/** One step of the fallback plan version allocation calculation. */
public interface FallbackPlanVersionAllocationAdjuster {
    String describe();

    double adjust(FallbackPlanVersionAllocation item, double value);
}
