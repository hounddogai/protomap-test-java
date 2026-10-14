package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPaymentScheduleItemRules {
    private FallbackPaymentScheduleItemRules() {}

    public static FallbackPaymentScheduleItemValidator defaultFallbackPaymentScheduleItemValidator() {
        return new FallbackPaymentScheduleItemValidator(
                new ArrayList<>(List.of(
                        new FallbackPaymentScheduleItemThresholdRangeRule(4.4, 4823.9),
                        new FallbackPaymentScheduleItemLabelLengthRule(255),
                        new FallbackPaymentScheduleItemRequiredLabelRule("fallback payment schedule item needs an entry"),
                        new FallbackPaymentScheduleItemAllowedCountryRule(new ArrayList<>(List.of("capped"))),
                        new FallbackPaymentScheduleItemCodePrefixRule("OPS"),
                        new FallbackPaymentScheduleItemCountryLengthRule(16))));
    }
}
