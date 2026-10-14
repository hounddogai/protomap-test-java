package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record TemplateRuleRequiredCodeRule(String message) implements TemplateRuleRule {
    @Override
    public List<String> check(TemplateRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
