package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public record TemplatePolicyRequiredNameRule(String message) implements TemplatePolicyRule {
    @Override
    public List<String> check(TemplatePolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
