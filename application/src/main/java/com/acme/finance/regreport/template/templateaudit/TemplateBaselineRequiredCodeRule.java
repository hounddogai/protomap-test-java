package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record TemplateBaselineRequiredCodeRule(String message) implements TemplateBaselineRule {
    @Override
    public List<String> check(TemplateBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
