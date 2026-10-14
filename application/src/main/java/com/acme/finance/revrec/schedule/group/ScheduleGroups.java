package com.acme.finance.revrec.schedule.group;

import java.util.ArrayList;

public final class ScheduleGroups {
    private ScheduleGroups() {}

    /** Starts a schedule group in status created. */
    public static ScheduleGroup newScheduleGroup(String code, String label) {
        return new ScheduleGroup(code, label, "", 0.0, 0, new ArrayList<>(), 0.0, ScheduleGroupStatus.CREATED);
    }
}
