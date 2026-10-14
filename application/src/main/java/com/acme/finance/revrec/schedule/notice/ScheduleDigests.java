package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;

public final class ScheduleDigests {
    private ScheduleDigests() {}

    /** Starts a schedule digest in status proposed. */
    public static ScheduleDigest newScheduleDigest(String code, String label) {
        return new ScheduleDigest(
                code,
                label,
                "",
                new ArrayList<>(),
                "",
                "",
                0,
                0.0,
                "",
                ScheduleDigestStatus.PROPOSED);
    }
}
