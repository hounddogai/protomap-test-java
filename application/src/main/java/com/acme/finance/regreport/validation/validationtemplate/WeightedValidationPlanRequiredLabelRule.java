package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record WeightedValidationPlanRequiredLabelRule(String message) implements WeightedValidationPlanRule {
    @Override
    public List<String> check(WeightedValidationPlan item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
