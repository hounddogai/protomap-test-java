package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public record RegionalPoolTierRequiredLabelRule(String message) implements RegionalPoolTierRule {
    @Override
    public List<String> check(RegionalPoolTier item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
