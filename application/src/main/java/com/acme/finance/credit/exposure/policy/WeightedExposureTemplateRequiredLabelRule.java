package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public record WeightedExposureTemplateRequiredLabelRule(String message) implements WeightedExposureTemplateRule {
    @Override
    public List<String> check(WeightedExposureTemplate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
