package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingLimitBreachCheckpointRequiredLabelRule(
        String message) implements PendingLimitBreachCheckpointRule {
    @Override
    public List<String> check(PendingLimitBreachCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
