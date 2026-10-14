package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;

public record TemplatePreferenceSummaryLengthRule(int maxLength) implements TemplatePreferenceRule {
    @Override
    public List<String> check(TemplatePreference item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
