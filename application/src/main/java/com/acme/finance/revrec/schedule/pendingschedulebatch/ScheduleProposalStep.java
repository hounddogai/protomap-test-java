package com.acme.finance.revrec.schedule.pendingschedulebatch;

/** One step of the schedule proposal calculation. */
public interface ScheduleProposalStep {
    String describe();

    double adjust(ScheduleProposal item, double value);
}
