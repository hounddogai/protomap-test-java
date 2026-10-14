package com.acme.finance.leasing.paymentschedule.rollup;

public final class PaymentScheduleReviews {
    private PaymentScheduleReviews() {}

    /** Starts a payment schedule review in status planned. */
    public static PaymentScheduleReview newPaymentScheduleReview(String code, String title) {
        return new PaymentScheduleReview(code, title, "", 0, "", PaymentScheduleReviewStatus.PLANNED);
    }
}
