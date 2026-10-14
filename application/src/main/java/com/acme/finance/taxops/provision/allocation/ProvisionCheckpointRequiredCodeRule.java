package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionCheckpointRequiredCodeRule(String message) implements ProvisionCheckpointRule {
    @Override
    public List<String> check(ProvisionCheckpoint item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
