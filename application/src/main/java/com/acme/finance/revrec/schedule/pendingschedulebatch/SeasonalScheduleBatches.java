package com.acme.finance.revrec.schedule.pendingschedulebatch;

public final class SeasonalScheduleBatches {
    private SeasonalScheduleBatches() {}

    /** Starts a seasonal schedule batch in status requested. */
    public static SeasonalScheduleBatch newSeasonalScheduleBatch(String code, String label) {
        return new SeasonalScheduleBatch(code, label, "", "", "", 0.0, "", SeasonalScheduleBatchStatus.REQUESTED);
    }
}
