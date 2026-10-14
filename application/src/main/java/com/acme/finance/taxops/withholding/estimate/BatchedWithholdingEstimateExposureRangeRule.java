package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingEstimateExposureRangeRule(
        double min,
        double max) implements BatchedWithholdingEstimateRule {
    @Override
    public List<String> check(BatchedWithholdingEstimate item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
