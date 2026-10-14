package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public record PoolOverrideRequiredLabelRule(String message) implements PoolOverrideRule {
    @Override
    public List<String> check(PoolOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
