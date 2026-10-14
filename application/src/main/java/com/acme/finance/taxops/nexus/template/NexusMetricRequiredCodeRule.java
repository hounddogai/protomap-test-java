package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public record NexusMetricRequiredCodeRule(String message) implements NexusMetricRule {
    @Override
    public List<String> check(NexusMetric item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
