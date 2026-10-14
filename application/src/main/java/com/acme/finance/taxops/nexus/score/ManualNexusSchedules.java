package com.acme.finance.taxops.nexus.score;

public final class ManualNexusSchedules {
    private ManualNexusSchedules() {}

    /** Starts a manual nexus schedule in status draft. */
    public static ManualNexusSchedule newManualNexusSchedule(String code, String name) {
        return new ManualNexusSchedule(code, name, 0, 0.0, 0, 0.0, "", "", "", ManualNexusScheduleStatus.DRAFT);
    }
}
