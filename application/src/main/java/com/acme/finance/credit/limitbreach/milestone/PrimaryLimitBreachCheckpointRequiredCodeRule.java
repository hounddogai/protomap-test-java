package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachCheckpointRequiredCodeRule(String message) implements PrimaryLimitBreachCheckpointRule {
    @Override
    public List<String> check(PrimaryLimitBreachCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
