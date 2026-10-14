package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusMappingUnitLengthRule(int maxLength) implements RollingNexusMappingRule {
    @Override
    public List<String> check(RollingNexusMapping item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
