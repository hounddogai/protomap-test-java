package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record WeightedTemplateBaselineRequiredLabelRule(String message) implements WeightedTemplateBaselineRule {
    @Override
    public List<String> check(WeightedTemplateBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
