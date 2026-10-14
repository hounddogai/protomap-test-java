package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingProvisionCheckpointCodePrefixRule(String prefix) implements PendingProvisionCheckpointRule {
    @Override
    public List<String> check(PendingProvisionCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
