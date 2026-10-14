package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;

public record TemplatePreferenceRequiredCodeRule(String message) implements TemplatePreferenceRule {
    @Override
    public List<String> check(TemplatePreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
