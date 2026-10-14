package com.acme.finance.leasing.paymentschedule.agreement;

public final class PaymentScheduleAgreements {
    private PaymentScheduleAgreements() {}

    /** Starts a payment schedule agreement in status planned. */
    public static PaymentScheduleAgreement newPaymentScheduleAgreement(String code, String label) {
        return new PaymentScheduleAgreement(code, label, "", "", 0, 0, "", "", PaymentScheduleAgreementStatus.PLANNED);
    }
}
