package com.acme.finance.investor.capitalcall.tier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallMappingPrincipalRangeRule(double min, double max) implements CapitalCallMappingRule {
    @Override
    public List<String> check(CapitalCallMapping item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
