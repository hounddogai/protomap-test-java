package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleItemRules {
    private PaymentScheduleItemRules() {}

    public static PaymentScheduleItemValidator defaultPaymentScheduleItemValidator() {
        return new PaymentScheduleItemValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleItemScoreRangeRule(0.4, 4199.2),
                        new PaymentScheduleItemCategoryLengthRule(16),
                        new PaymentScheduleItemRequiredNameRule("payment schedule item needs an entry"))));
    }
}
