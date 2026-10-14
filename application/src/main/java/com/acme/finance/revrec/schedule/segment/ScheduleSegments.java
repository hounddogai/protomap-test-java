package com.acme.finance.revrec.schedule.segment;

public final class ScheduleSegments {
    private ScheduleSegments() {}

    /** Starts a schedule segment in status open. */
    public static ScheduleSegment newScheduleSegment(String code, String name) {
        return new ScheduleSegment(code, name, 0.0, 0, "", "", 0, 0, ScheduleSegmentStatus.OPEN);
    }
}
