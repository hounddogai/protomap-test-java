package com.acme.finance.revrec.schedule.rollup;

import java.util.HashMap;

public final class GlobalScheduleNotices {
    private GlobalScheduleNotices() {}

    /** Starts a global schedule notice in status requested. */
    public static GlobalScheduleNotice newGlobalScheduleNotice(String code, String title) {
        return new GlobalScheduleNotice(
                code,
                title,
                new HashMap<>(),
                0.0,
                0,
                0.0,
                "",
                GlobalScheduleNoticeStatus.REQUESTED);
    }
}
