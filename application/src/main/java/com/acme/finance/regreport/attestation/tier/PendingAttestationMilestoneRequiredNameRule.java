package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingAttestationMilestoneRequiredNameRule(String message) implements PendingAttestationMilestoneRule {
    @Override
    public List<String> check(PendingAttestationMilestone item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
