package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusMappingRequiredCodeRule(String message) implements RollingNexusMappingRule {
    @Override
    public List<String> check(RollingNexusMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
