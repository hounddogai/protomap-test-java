package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedVendorSpendScheduleExposureRangeRule(
        double min,
        double max) implements BatchedVendorSpendScheduleRule {
    @Override
    public List<String> check(BatchedVendorSpendSchedule item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
