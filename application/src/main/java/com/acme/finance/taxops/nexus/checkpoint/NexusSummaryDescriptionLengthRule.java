package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record NexusSummaryDescriptionLengthRule(int maxLength) implements NexusSummaryRule {
    @Override
    public List<String> check(NexusSummary item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
