package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record SweepBaselineRequiredLabelRule(String message) implements SweepBaselineRule {
    @Override
    public List<String> check(SweepBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
