package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record TemplateAssignmentLocaleLengthRule(int maxLength) implements TemplateAssignmentRule {
    @Override
    public List<String> check(TemplateAssignment item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
