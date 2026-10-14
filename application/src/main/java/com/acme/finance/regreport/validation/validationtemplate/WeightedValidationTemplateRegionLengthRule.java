package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationTemplateRegionLengthRule(int maxLength) implements WeightedValidationTemplateRule {
    @Override
    public List<String> check(WeightedValidationTemplate item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
