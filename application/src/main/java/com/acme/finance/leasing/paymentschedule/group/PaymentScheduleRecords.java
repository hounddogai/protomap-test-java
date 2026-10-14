package com.acme.finance.leasing.paymentschedule.group;

public final class PaymentScheduleRecords {
    private PaymentScheduleRecords() {}

    /** Starts a payment schedule record in status requested. */
    public static PaymentScheduleRecord newPaymentScheduleRecord(String code, String label) {
        return new PaymentScheduleRecord(
                code,
                label,
                "",
                "",
                0.0,
                0.0,
                0.0,
                0,
                0.0,
                0,
                PaymentScheduleRecordStatus.REQUESTED);
    }
}
