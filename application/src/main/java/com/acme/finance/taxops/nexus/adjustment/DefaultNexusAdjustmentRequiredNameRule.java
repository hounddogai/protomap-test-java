package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DefaultNexusAdjustmentRequiredNameRule(String message) implements DefaultNexusAdjustmentRule {
    @Override
    public List<String> check(DefaultNexusAdjustment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
