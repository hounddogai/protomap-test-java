package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public record NexusCycleRequiredCurrencyRule(String message) implements NexusCycleRule {
    @Override
    public List<String> check(NexusCycle item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
