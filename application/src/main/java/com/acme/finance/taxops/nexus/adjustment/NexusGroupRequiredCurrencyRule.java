package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record NexusGroupRequiredCurrencyRule(String message) implements NexusGroupRule {
    @Override
    public List<String> check(NexusGroup item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
