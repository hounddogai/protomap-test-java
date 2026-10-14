package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPaymentScheduleOverrideRules {
    private WeightedPaymentScheduleOverrideRules() {}

    public static WeightedPaymentScheduleOverrideValidator defaultWeightedPaymentScheduleOverrideValidator() {
        return new WeightedPaymentScheduleOverrideValidator(
                new ArrayList<>(List.of(
                        new WeightedPaymentScheduleOverrideRequiredNameRule(
                                "weighted payment schedule override needs this field"),
                        new WeightedPaymentScheduleOverrideRequiredContactEmailRule(
                                "weighted payment schedule override needs a value"),
                        new WeightedPaymentScheduleOverrideAllowedContactEmailRule(
                                new ArrayList<>(List.of("manual", "seasonal"))),
                        new WeightedPaymentScheduleOverrideCodeLengthRule(120))));
    }
}
