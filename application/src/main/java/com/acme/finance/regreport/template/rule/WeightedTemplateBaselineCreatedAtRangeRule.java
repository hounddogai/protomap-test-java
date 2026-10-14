package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record WeightedTemplateBaselineCreatedAtRangeRule(int min, int max) implements WeightedTemplateBaselineRule {
    @Override
    public List<String> check(WeightedTemplateBaseline item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
