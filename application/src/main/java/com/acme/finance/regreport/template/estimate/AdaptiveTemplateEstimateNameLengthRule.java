package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateEstimateNameLengthRule(int maxLength) implements AdaptiveTemplateEstimateRule {
    @Override
    public List<String> check(AdaptiveTemplateEstimate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
