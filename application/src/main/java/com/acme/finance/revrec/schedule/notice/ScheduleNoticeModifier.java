package com.acme.finance.revrec.schedule.notice;

/** One step of the schedule notice calculation. */
public interface ScheduleNoticeModifier {
    String describe();

    double adjust(ScheduleNotice item, double value);
}
