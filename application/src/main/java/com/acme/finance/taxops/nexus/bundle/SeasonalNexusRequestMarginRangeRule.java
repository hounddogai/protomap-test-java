package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusRequestMarginRangeRule(double min, double max) implements SeasonalNexusRequestRule {
    @Override
    public List<String> check(SeasonalNexusRequest item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
