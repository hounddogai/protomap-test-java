package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DefaultNexusAdjustmentUnitLengthRule(int maxLength) implements DefaultNexusAdjustmentRule {
    @Override
    public List<String> check(DefaultNexusAdjustment item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
