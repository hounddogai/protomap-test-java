package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record RegionalPoolTierCostRangeRule(double min, double max) implements RegionalPoolTierRule {
    @Override
    public List<String> check(RegionalPoolTier item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
