package com.acme.finance.taxops.withholding.bundle;

/** One step of the withholding milestone calculation. */
public interface WithholdingMilestoneStep {
    String describe();

    double adjust(WithholdingMilestone item, double value);
}
