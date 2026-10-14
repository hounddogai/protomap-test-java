package com.acme.finance.taxops.taxlot.forecast;

public final class ScheduledTaxLotCheckpoints {
    private ScheduledTaxLotCheckpoints() {}

    /** Starts a scheduled tax lot checkpoint in status requested. */
    public static ScheduledTaxLotCheckpoint newScheduledTaxLotCheckpoint(String code, String title) {
        return new ScheduledTaxLotCheckpoint(
                code,
                title,
                false,
                false,
                "",
                0,
                "",
                ScheduledTaxLotCheckpointStatus.REQUESTED);
    }
}
