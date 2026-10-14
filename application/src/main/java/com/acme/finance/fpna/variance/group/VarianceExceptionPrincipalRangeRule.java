package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public record VarianceExceptionPrincipalRangeRule(double min, double max) implements VarianceExceptionRule {
    @Override
    public List<String> check(VarianceException item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
