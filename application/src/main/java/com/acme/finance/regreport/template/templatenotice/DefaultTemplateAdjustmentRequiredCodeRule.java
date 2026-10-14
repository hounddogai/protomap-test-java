package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateAdjustmentRequiredCodeRule(String message) implements DefaultTemplateAdjustmentRule {
    @Override
    public List<String> check(DefaultTemplateAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
