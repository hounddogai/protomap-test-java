package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record CappedVarianceTemplateWeightRangeRule(double min, double max) implements CappedVarianceTemplateRule {
    @Override
    public List<String> check(CappedVarianceTemplate item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
