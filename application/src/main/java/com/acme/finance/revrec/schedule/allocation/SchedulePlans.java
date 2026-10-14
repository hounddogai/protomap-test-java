package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;

public final class SchedulePlans {
    private SchedulePlans() {}

    /** Starts a schedule plan in status idle. */
    public static SchedulePlan newSchedulePlan(String code, String name) {
        return new SchedulePlan(code, name, new ArrayList<>(), 0, "", 0, SchedulePlanStatus.IDLE);
    }
}
