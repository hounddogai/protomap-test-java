package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public record TemplateOverrideLabelLengthRule(int maxLength) implements TemplateOverrideRule {
    @Override
    public List<String> check(TemplateOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
