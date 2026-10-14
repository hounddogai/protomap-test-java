package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public record TemplateSummaryUnitLengthRule(int maxLength) implements TemplateSummaryRule {
    @Override
    public List<String> check(TemplateSummary item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
