package com.acme.finance.revrec.schedule.notice;

/** One step of the schedule digest calculation. */
public interface ScheduleDigestFactor {
    String describe();

    double adjust(ScheduleDigest item, double value);
}
