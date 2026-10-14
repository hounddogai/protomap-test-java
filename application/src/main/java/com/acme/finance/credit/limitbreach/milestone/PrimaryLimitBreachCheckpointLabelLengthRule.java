package com.acme.finance.credit.limitbreach.milestone;

import java.util.ArrayList;
import java.util.List;

public record PrimaryLimitBreachCheckpointLabelLengthRule(int maxLength) implements PrimaryLimitBreachCheckpointRule {
    @Override
    public List<String> check(PrimaryLimitBreachCheckpoint item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
