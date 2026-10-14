package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveProvisionCheckpointCostCenterLengthRule(
        int maxLength) implements AdaptiveProvisionCheckpointRule {
    @Override
    public List<String> check(AdaptiveProvisionCheckpoint item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
