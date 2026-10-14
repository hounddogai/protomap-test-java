package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record TemplatePolicyRequiredCodeRule(String message) implements TemplatePolicyRule {
    @Override
    public List<String> check(TemplatePolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
