package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record TemplateAssignmentRequiredLocaleRule(String message) implements TemplateAssignmentRule {
    @Override
    public List<String> check(TemplateAssignment item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
