package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentThresholdRequiredLabelRule(
        String message) implements ScheduledCommitmentThresholdRule {
    @Override
    public List<String> check(ScheduledCommitmentThreshold item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
