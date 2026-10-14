package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateEstimateCodeLengthRule(int maxLength) implements DefaultTemplateEstimateRule {
    @Override
    public List<String> check(DefaultTemplateEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
