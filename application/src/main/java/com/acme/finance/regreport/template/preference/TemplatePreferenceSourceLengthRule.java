package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;

public record TemplatePreferenceSourceLengthRule(int maxLength) implements TemplatePreferenceRule {
    @Override
    public List<String> check(TemplatePreference item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
