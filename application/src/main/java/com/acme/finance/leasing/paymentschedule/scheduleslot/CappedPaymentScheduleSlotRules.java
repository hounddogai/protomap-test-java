package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public final class CappedPaymentScheduleSlotRules {
    private CappedPaymentScheduleSlotRules() {}

    public static CappedPaymentScheduleSlotValidator defaultCappedPaymentScheduleSlotValidator() {
        return new CappedPaymentScheduleSlotValidator(
                new ArrayList<>(List.of(
                        new CappedPaymentScheduleSlotCodeLengthRule(255),
                        new CappedPaymentScheduleSlotRequiredNameRule("capped payment schedule slot needs an entry"),
                        new CappedPaymentScheduleSlotNameLengthRule(16),
                        new CappedPaymentScheduleSlotInterestRateRangeRule(7.4, 94.9),
                        new CappedPaymentScheduleSlotRevisionRangeRule(80, 255),
                        new CappedPaymentScheduleSlotSourceLengthRule(3600))));
    }
}
