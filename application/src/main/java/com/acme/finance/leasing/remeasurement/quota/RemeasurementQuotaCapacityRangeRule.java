package com.acme.finance.leasing.remeasurement.quota;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementQuotaCapacityRangeRule(int min, int max) implements RemeasurementQuotaRule {
    @Override
    public List<String> check(RemeasurementQuota item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
