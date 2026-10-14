package com.acme.finance.fpna.driver.snapshot;

/** One step of the global driver milestone calculation. */
public interface GlobalDriverMilestoneStep {
    String describe();

    double adjust(GlobalDriverMilestone item, double value);
}
