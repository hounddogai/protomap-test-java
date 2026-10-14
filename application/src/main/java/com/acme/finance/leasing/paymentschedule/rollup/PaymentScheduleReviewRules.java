package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleReviewRules {
    private PaymentScheduleReviewRules() {}

    public static PaymentScheduleReviewValidator defaultPaymentScheduleReviewValidator() {
        return new PaymentScheduleReviewValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleReviewCodeLengthRule(1000),
                        new PaymentScheduleReviewSourceLengthRule(255),
                        new PaymentScheduleReviewChannelLengthRule(64),
                        new PaymentScheduleReviewRequiredCodeRule("payment schedule review needs this field"),
                        new PaymentScheduleReviewAllowedTitleRule(new ArrayList<>(List.of("primary"))))));
    }
}
