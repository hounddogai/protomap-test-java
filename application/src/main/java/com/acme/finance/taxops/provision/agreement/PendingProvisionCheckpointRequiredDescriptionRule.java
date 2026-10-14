package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionCheckpointRequiredDescriptionRule(
        String message) implements PendingProvisionCheckpointRule {
    @Override
    public List<String> check(PendingProvisionCheckpoint item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
