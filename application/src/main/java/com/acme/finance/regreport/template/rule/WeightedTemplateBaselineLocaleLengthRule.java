package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record WeightedTemplateBaselineLocaleLengthRule(int maxLength) implements WeightedTemplateBaselineRule {
    @Override
    public List<String> check(WeightedTemplateBaseline item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
