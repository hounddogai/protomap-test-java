package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.List;

/** A rule a payment schedule review must pass. Check returns its problems, or none. */
public interface PaymentScheduleReviewRule {
    List<String> check(PaymentScheduleReview item);
}
