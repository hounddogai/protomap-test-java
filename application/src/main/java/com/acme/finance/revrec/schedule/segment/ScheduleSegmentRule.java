package com.acme.finance.revrec.schedule.segment;

import java.util.List;

/** A rule a schedule segment must pass. Check returns its problems, or none. */
public interface ScheduleSegmentRule {
    List<String> check(ScheduleSegment item);
}
