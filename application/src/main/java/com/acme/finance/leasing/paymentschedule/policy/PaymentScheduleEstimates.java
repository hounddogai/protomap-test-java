package com.acme.finance.leasing.paymentschedule.policy;

public final class PaymentScheduleEstimates {
    private PaymentScheduleEstimates() {}

    /** Starts a payment schedule estimate in status planned. */
    public static PaymentScheduleEstimate newPaymentScheduleEstimate(String code, String label) {
        return new PaymentScheduleEstimate(
                code,
                label,
                "",
                0.0,
                "",
                0,
                0,
                "",
                0,
                "",
                PaymentScheduleEstimateStatus.PLANNED);
    }
}
