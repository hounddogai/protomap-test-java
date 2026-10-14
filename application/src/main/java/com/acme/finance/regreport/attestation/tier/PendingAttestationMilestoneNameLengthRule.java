package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingAttestationMilestoneNameLengthRule(int maxLength) implements PendingAttestationMilestoneRule {
    @Override
    public List<String> check(PendingAttestationMilestone item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
