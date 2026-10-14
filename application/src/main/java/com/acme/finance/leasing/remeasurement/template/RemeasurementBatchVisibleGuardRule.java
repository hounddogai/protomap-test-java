package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementBatchVisibleGuardRule(double limit) implements RemeasurementBatchRule {
    @Override
    public List<String> check(RemeasurementBatch item) {
        if (item.isVisible() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while visible", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
