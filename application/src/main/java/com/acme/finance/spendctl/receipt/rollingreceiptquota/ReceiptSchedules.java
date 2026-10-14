package com.acme.finance.spendctl.receipt.rollingreceiptquota;

public final class ReceiptSchedules {
    private ReceiptSchedules() {}

    /** Starts a receipt schedule in status idle. */
    public static ReceiptSchedule newReceiptSchedule(String code, String name) {
        return new ReceiptSchedule(code, name, "", 0, 0, false, "", ReceiptScheduleStatus.IDLE);
    }
}
