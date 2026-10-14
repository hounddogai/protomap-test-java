package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusCycleRequiredNameRule(String message) implements GlobalNexusCycleRule {
    @Override
    public List<String> check(GlobalNexusCycle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
