package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record TemplateRuleCodeLengthRule(int maxLength) implements TemplateRuleRule {
    @Override
    public List<String> check(TemplateRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
