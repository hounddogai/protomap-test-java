package com.acme.finance.fpna.planversion.allocation;

/** One step of the pending plan version item calculation. */
public interface PendingPlanVersionItemAdjuster {
    String describe();

    double adjust(PendingPlanVersionItem item, double value);
}
