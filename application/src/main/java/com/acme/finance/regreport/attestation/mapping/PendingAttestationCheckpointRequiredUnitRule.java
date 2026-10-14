package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public record PendingAttestationCheckpointRequiredUnitRule(String message) implements PendingAttestationCheckpointRule {
    @Override
    public List<String> check(PendingAttestationCheckpoint item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
