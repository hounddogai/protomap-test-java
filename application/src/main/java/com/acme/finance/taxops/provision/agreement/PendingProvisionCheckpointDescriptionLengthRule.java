package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionCheckpointDescriptionLengthRule(int maxLength) implements PendingProvisionCheckpointRule {
    @Override
    public List<String> check(PendingProvisionCheckpoint item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
