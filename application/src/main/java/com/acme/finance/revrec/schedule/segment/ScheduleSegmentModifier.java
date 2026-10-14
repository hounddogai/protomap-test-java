package com.acme.finance.revrec.schedule.segment;

/** One step of the schedule segment calculation. */
public interface ScheduleSegmentModifier {
    String describe();

    double adjust(ScheduleSegment item, double value);
}
