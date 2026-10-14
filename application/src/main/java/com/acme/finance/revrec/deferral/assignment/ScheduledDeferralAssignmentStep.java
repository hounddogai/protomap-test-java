package com.acme.finance.revrec.deferral.assignment;

/** One step of the scheduled deferral assignment calculation. */
public interface ScheduledDeferralAssignmentStep {
    String describe();

    double adjust(ScheduledDeferralAssignment item, double value);
}
