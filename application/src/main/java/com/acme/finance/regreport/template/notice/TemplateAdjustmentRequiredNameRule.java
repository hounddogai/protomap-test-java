package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public record TemplateAdjustmentRequiredNameRule(String message) implements TemplateAdjustmentRule {
    @Override
    public List<String> check(TemplateAdjustment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
