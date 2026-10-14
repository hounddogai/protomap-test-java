package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.List;

public record PendingCollateralThresholdExposureRangeRule(
        double min,
        double max) implements PendingCollateralThresholdRule {
    @Override
    public List<String> check(PendingCollateralThreshold item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
