package com.acme.finance.revrec.schedule.variance;

/** One step of the schedule slot calculation. */
public interface ScheduleSlotAdjuster {
    String describe();

    double adjust(ScheduleSlot item, double value);
}
