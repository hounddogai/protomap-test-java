package com.acme.finance.regreport.statutoryreturn.claim;

public final class ScheduledStatutoryReturnRecords {
    private ScheduledStatutoryReturnRecords() {}

    /** Starts a scheduled statutory return record in status planned. */
    public static ScheduledStatutoryReturnRecord newScheduledStatutoryReturnRecord(String code, String title) {
        return new ScheduledStatutoryReturnRecord(
                code,
                title,
                0.0,
                0,
                false,
                ScheduledStatutoryReturnRecordStatus.PLANNED);
    }
}
