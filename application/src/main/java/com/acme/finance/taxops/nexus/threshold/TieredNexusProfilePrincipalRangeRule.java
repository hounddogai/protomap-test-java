package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record TieredNexusProfilePrincipalRangeRule(double min, double max) implements TieredNexusProfileRule {
    @Override
    public List<String> check(TieredNexusProfile item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
