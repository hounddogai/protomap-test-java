package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleSnapshotExposureRangeRule(double min, double max) implements PaymentScheduleSnapshotRule {
    @Override
    public List<String> check(PaymentScheduleSnapshot item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
