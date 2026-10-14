package com.acme.finance.revrec.schedule.schedulenotice;

/** One step of the strict schedule notice calculation. */
public interface StrictScheduleNoticeFactor {
    String describe();

    double adjust(StrictScheduleNotice item, double value);
}
