package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record TieredNexusProfileRequiredLabelRule(String message) implements TieredNexusProfileRule {
    @Override
    public List<String> check(TieredNexusProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
