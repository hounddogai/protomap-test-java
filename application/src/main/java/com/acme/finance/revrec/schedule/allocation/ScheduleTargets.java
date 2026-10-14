package com.acme.finance.revrec.schedule.allocation;

public final class ScheduleTargets {
    private ScheduleTargets() {}

    /** Starts a schedule target in status planned. */
    public static ScheduleTarget newScheduleTarget(String code, String name) {
        return new ScheduleTarget(code, name, 0, false, 0.0, 0.0, 0, 0.0, 0, ScheduleTargetStatus.PLANNED);
    }
}
