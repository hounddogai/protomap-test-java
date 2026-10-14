package com.acme.finance.fpna.variance.request;

import java.util.ArrayList;
import java.util.List;

public record VarianceRequestRatioRangeRule(double min, double max) implements VarianceRequestRule {
    @Override
    public List<String> check(VarianceRequest item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
