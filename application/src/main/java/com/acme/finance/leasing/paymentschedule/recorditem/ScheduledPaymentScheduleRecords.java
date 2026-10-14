package com.acme.finance.leasing.paymentschedule.recorditem;

public final class ScheduledPaymentScheduleRecords {
    private ScheduledPaymentScheduleRecords() {}

    /** Starts a scheduled payment schedule record in status open. */
    public static ScheduledPaymentScheduleRecord newScheduledPaymentScheduleRecord(String code, String label) {
        return new ScheduledPaymentScheduleRecord(
                code,
                label,
                "",
                0,
                0.0,
                0.0,
                "",
                0,
                "",
                0,
                "",
                ScheduledPaymentScheduleRecordStatus.OPEN);
    }
}
