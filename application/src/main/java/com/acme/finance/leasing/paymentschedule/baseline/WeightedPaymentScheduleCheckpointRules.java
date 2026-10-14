package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPaymentScheduleCheckpointRules {
    private WeightedPaymentScheduleCheckpointRules() {}

    public static WeightedPaymentScheduleCheckpointValidator defaultWeightedPaymentScheduleCheckpointValidator() {
        return new WeightedPaymentScheduleCheckpointValidator(
                new ArrayList<>(List.of(
                        new WeightedPaymentScheduleCheckpointCodePrefixRule("OPS"),
                        new WeightedPaymentScheduleCheckpointContactEmailLengthRule(64),
                        new WeightedPaymentScheduleCheckpointMarginRangeRule(2.9, 1580.6),
                        new WeightedPaymentScheduleCheckpointChannelLengthRule(3600))));
    }
}
