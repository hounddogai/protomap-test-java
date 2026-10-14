package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;

public record TemplatePreferenceRequiredSourceRule(String message) implements TemplatePreferenceRule {
    @Override
    public List<String> check(TemplatePreference item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
