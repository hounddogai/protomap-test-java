package com.acme.finance.fpna.planversion.item;

/** One step of the plan version item calculation. */
public interface PlanVersionItemStep {
    String describe();

    double adjust(PlanVersionItem item, double value);
}
