package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record AttestationCheckpointPriorityRangeRule(int min, int max) implements AttestationCheckpointRule {
    @Override
    public List<String> check(AttestationCheckpoint item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
