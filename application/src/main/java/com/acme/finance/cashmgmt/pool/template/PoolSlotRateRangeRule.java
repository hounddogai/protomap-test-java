package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public record PoolSlotRateRangeRule(double min, double max) implements PoolSlotRule {
    @Override
    public List<String> check(PoolSlot item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
