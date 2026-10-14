package com.acme.finance.taxops.nexus.schedule;

public final class FallbackNexusSchedules {
    private FallbackNexusSchedules() {}

    /** Starts a fallback nexus schedule in status draft. */
    public static FallbackNexusSchedule newFallbackNexusSchedule(String code, String name) {
        return new FallbackNexusSchedule(code, name, 0, "", 0, 0.0, "", "", FallbackNexusScheduleStatus.DRAFT);
    }
}
