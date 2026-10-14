package com.acme.finance.leasing.paymentschedule.draft;

public final class PaymentScheduleDrafts {
    private PaymentScheduleDrafts() {}

    /** Starts a payment schedule draft in status draft. */
    public static PaymentScheduleDraft newPaymentScheduleDraft(String code, String title) {
        return new PaymentScheduleDraft(code, title, "", "", 0, PaymentScheduleDraftStatus.DRAFT);
    }
}
