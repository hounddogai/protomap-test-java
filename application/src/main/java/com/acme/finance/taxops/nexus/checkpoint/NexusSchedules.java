package com.acme.finance.taxops.nexus.checkpoint;

public final class NexusSchedules {
    private NexusSchedules() {}

    /** Starts a nexus schedule in status planned. */
    public static NexusSchedule newNexusSchedule(String code, String label) {
        return new NexusSchedule(code, label, "", 0.0, "", "", NexusScheduleStatus.PLANNED);
    }
}
