package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingAttestationMilestoneRatioRangeRule(
        double min,
        double max) implements PendingAttestationMilestoneRule {
    @Override
    public List<String> check(PendingAttestationMilestone item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
