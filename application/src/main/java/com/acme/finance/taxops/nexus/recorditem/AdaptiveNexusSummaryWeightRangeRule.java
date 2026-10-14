package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveNexusSummaryWeightRangeRule(double min, double max) implements AdaptiveNexusSummaryRule {
    @Override
    public List<String> check(AdaptiveNexusSummary item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
