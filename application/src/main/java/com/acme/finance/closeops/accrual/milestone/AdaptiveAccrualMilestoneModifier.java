package com.acme.finance.closeops.accrual.milestone;

/** One step of the adaptive accrual milestone calculation. */
public interface AdaptiveAccrualMilestoneModifier {
    String describe();

    double adjust(AdaptiveAccrualMilestone item, double value);
}
