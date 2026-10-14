package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;

public record TemplateTargetMarginRangeRule(double min, double max) implements TemplateTargetRule {
    @Override
    public List<String> check(TemplateTarget item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
