package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallTemplateMinimumRangeRule(double min, double max) implements CapitalCallTemplateRule {
    @Override
    public List<String> check(CapitalCallTemplate item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
