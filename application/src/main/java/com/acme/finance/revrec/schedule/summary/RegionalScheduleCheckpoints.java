package com.acme.finance.revrec.schedule.summary;

public final class RegionalScheduleCheckpoints {
    private RegionalScheduleCheckpoints() {}

    /** Starts a regional schedule checkpoint in status planned. */
    public static RegionalScheduleCheckpoint newRegionalScheduleCheckpoint(String code, String title) {
        return new RegionalScheduleCheckpoint(
                code,
                title,
                0,
                "",
                "",
                0,
                0,
                0.0,
                RegionalScheduleCheckpointStatus.PLANNED);
    }
}
