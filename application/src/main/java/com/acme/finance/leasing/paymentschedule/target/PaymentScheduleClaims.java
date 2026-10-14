package com.acme.finance.leasing.paymentschedule.target;

public final class PaymentScheduleClaims {
    private PaymentScheduleClaims() {}

    /** Starts a payment schedule claim in status planned. */
    public static PaymentScheduleClaim newPaymentScheduleClaim(String code, String title) {
        return new PaymentScheduleClaim(code, title, 0, 0.0, 0, 0.0, 0, 0.0, PaymentScheduleClaimStatus.PLANNED);
    }
}
