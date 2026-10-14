package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;

public final class SchedulePolicies {
    private SchedulePolicies() {}

    /** Starts a schedule policy in status proposed. */
    public static SchedulePolicy newSchedulePolicy(String code, String name) {
        return new SchedulePolicy(code, name, 0, "", new ArrayList<>(), SchedulePolicyStatus.PROPOSED);
    }
}
