package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleOverrideRules {
    private PaymentScheduleOverrideRules() {}

    public static PaymentScheduleOverrideValidator defaultPaymentScheduleOverrideValidator() {
        return new PaymentScheduleOverrideValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleOverrideCountryLengthRule(64),
                        new PaymentScheduleOverrideRequiredTitleRule("payment schedule override needs this field"),
                        new PaymentScheduleOverrideBookingDateRangeRule(255, 1000),
                        new PaymentScheduleOverrideCodePrefixRule("X"),
                        new PaymentScheduleOverrideRetriesRangeRule(32, 255),
                        new PaymentScheduleOverrideTagsLimitRule(16, new ArrayList<>(List.of("adaptive", "scheduled"))))));
    }
}
