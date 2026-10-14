package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionCheckpointLimitRangeRule(int min, int max) implements PendingProvisionCheckpointRule {
    @Override
    public List<String> check(PendingProvisionCheckpoint item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
