package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedBillingCheckpointCodePrefixRule(String prefix) implements BatchedBillingCheckpointRule {
    @Override
    public List<String> check(BatchedBillingCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
