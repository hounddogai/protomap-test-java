package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;

public final class SchedulePreferences {
    private SchedulePreferences() {}

    /** Starts a schedule preference in status planned. */
    public static SchedulePreference newSchedulePreference(String code, String title) {
        return new SchedulePreference(
                code,
                title,
                0.0,
                "",
                "",
                false,
                "",
                new ArrayList<>(),
                0,
                SchedulePreferenceStatus.PLANNED);
    }
}
