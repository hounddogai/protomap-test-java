package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RollingNexusMappingRequiredLocaleRule(String message) implements RollingNexusMappingRule {
    @Override
    public List<String> check(RollingNexusMapping item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
