package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionCheckpointVisibleGuardRule(int limit) implements ProvisionCheckpointRule {
    @Override
    public List<String> check(ProvisionCheckpoint item) {
        if (item.isVisible() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while visible", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
