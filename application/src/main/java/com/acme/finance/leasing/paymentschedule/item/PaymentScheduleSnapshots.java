package com.acme.finance.leasing.paymentschedule.item;

public final class PaymentScheduleSnapshots {
    private PaymentScheduleSnapshots() {}

    /** Starts a payment schedule snapshot in status open. */
    public static PaymentScheduleSnapshot newPaymentScheduleSnapshot(String code, String label) {
        return new PaymentScheduleSnapshot(code, label, 0, 0.0, "", false, 0.0, "", PaymentScheduleSnapshotStatus.OPEN);
    }
}
