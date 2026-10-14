package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.List;

public record NexusBatchRequiredPhoneRule(String message) implements NexusBatchRule {
    @Override
    public List<String> check(NexusBatch item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
