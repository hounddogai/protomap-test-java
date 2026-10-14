package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackPaymentScheduleItemThresholdRangeRule(
        double min,
        double max) implements FallbackPaymentScheduleItemRule {
    @Override
    public List<String> check(FallbackPaymentScheduleItem item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
