package com.acme.finance.revrec.schedule.allocation;

/** One step of the schedule allocation calculation. */
public interface ScheduleAllocationStep {
    String describe();

    double adjust(ScheduleAllocation item, double value);
}
