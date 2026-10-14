package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedBillingCheckpointRequiredLocaleRule(String message) implements BatchedBillingCheckpointRule {
    @Override
    public List<String> check(BatchedBillingCheckpoint item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
