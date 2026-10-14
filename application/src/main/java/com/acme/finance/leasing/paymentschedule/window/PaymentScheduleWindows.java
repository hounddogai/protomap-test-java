package com.acme.finance.leasing.paymentschedule.window;

public final class PaymentScheduleWindows {
    private PaymentScheduleWindows() {}

    /** Starts a payment schedule window in status planned. */
    public static PaymentScheduleWindow newPaymentScheduleWindow(String code, String name) {
        return new PaymentScheduleWindow(code, name, "", 0.0, false, false, 0, PaymentScheduleWindowStatus.PLANNED);
    }
}
