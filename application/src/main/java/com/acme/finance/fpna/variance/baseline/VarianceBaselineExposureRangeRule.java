package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;

public record VarianceBaselineExposureRangeRule(double min, double max) implements VarianceBaselineRule {
    @Override
    public List<String> check(VarianceBaseline item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
