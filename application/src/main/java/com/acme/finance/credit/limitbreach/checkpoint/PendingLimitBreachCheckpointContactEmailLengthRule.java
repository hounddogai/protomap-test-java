package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PendingLimitBreachCheckpointContactEmailLengthRule(
        int maxLength) implements PendingLimitBreachCheckpointRule {
    @Override
    public List<String> check(PendingLimitBreachCheckpoint item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
