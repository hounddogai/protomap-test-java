package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.List;

public record SweepTemplateRequiredTimezoneRule(String message) implements SweepTemplateRule {
    @Override
    public List<String> check(SweepTemplate item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
