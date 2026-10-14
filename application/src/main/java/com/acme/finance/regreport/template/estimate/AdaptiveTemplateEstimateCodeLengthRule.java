package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateEstimateCodeLengthRule(int maxLength) implements AdaptiveTemplateEstimateRule {
    @Override
    public List<String> check(AdaptiveTemplateEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
