package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedBillingCheckpointNameLengthRule(int maxLength) implements BatchedBillingCheckpointRule {
    @Override
    public List<String> check(BatchedBillingCheckpoint item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
