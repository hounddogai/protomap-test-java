package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleEntryRules {
    private PaymentScheduleEntryRules() {}

    public static PaymentScheduleEntryValidator defaultPaymentScheduleEntryValidator() {
        return new PaymentScheduleEntryValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleEntryThresholdRangeRule(8.5, 3013.9),
                        new PaymentScheduleEntryTaxRateRangeRule(0.6, 273.7),
                        new PaymentScheduleEntryRequiredSourceRule("payment schedule entry needs a value"),
                        new PaymentScheduleEntryNameLengthRule(3600),
                        new PaymentScheduleEntryAllowedChannelRule(new ArrayList<>()))));
    }
}
