package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingLimitBreachCheckpointLabelLengthRule(int maxLength) implements PendingLimitBreachCheckpointRule {
    @Override
    public List<String> check(PendingLimitBreachCheckpoint item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
