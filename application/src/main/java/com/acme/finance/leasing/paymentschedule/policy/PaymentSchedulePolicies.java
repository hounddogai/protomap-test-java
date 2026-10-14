package com.acme.finance.leasing.paymentschedule.policy;

public final class PaymentSchedulePolicies {
    private PaymentSchedulePolicies() {}

    /** Starts a payment schedule policy in status planned. */
    public static PaymentSchedulePolicy newPaymentSchedulePolicy(String code, String title) {
        return new PaymentSchedulePolicy(code, title, "", 0.0, "", 0, PaymentSchedulePolicyStatus.PLANNED);
    }
}
