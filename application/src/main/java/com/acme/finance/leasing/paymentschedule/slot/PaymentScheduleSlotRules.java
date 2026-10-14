package com.acme.finance.leasing.paymentschedule.slot;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleSlotRules {
    private PaymentScheduleSlotRules() {}

    public static PaymentScheduleSlotValidator defaultPaymentScheduleSlotValidator() {
        return new PaymentScheduleSlotValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleSlotRequiredChannelRule("payment schedule slot needs an entry"),
                        new PaymentScheduleSlotRatioRangeRule(8.5, 2906.9),
                        new PaymentScheduleSlotAllowedNameRule(new ArrayList<>()),
                        new PaymentScheduleSlotChannelLengthRule(64),
                        new PaymentScheduleSlotTenorDaysRangeRule(80, 120),
                        new PaymentScheduleSlotCodeLengthRule(3600))));
    }
}
