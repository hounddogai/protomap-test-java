package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationTemplateRequiredRegionRule(String message) implements WeightedValidationTemplateRule {
    @Override
    public List<String> check(WeightedValidationTemplate item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
