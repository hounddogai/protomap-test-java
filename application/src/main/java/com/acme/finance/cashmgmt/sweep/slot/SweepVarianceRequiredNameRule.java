package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record SweepVarianceRequiredNameRule(String message) implements SweepVarianceRule {
    @Override
    public List<String> check(SweepVariance item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
