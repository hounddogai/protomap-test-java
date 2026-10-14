package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;

public record WeightedTemplateDigestWeightRangeRule(double min, double max) implements WeightedTemplateDigestRule {
    @Override
    public List<String> check(WeightedTemplateDigest item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
