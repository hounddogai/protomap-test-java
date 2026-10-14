package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateEstimateRequiredCodeRule(String message) implements AdaptiveTemplateEstimateRule {
    @Override
    public List<String> check(AdaptiveTemplateEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
