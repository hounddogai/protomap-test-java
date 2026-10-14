package com.acme.finance.leasing.remeasurement.policy;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementPolicyArchivedGuardRule(int limit) implements RemeasurementPolicyRule {
    @Override
    public List<String> check(RemeasurementPolicy item) {
        if (item.isArchived() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while archived", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
