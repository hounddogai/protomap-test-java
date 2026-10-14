package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public record NexusMetricDescriptionLengthRule(int maxLength) implements NexusMetricRule {
    @Override
    public List<String> check(NexusMetric item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
