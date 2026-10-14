package com.acme.finance.closeops.accrual.notice;

/** One step of the accrual milestone calculation. */
public interface AccrualMilestoneModifier {
    String describe();

    double adjust(AccrualMilestone item, double value);
}
