package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public record TemplateDraftDiscountRangeRule(double min, double max) implements TemplateDraftRule {
    @Override
    public List<String> check(TemplateDraft item) {
        double value = item.getDiscount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("discount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("discount %s is above %s", value, max));
        }
        return problems;
    }
}
