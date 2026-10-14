package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DefaultNexusAdjustmentNameLengthRule(int maxLength) implements DefaultNexusAdjustmentRule {
    @Override
    public List<String> check(DefaultNexusAdjustment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
