package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record BillingCheckpointRequiredCodeRule(String message) implements BillingCheckpointRule {
    @Override
    public List<String> check(BillingCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
