package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record AttestationCheckpointRequiredLabelRule(String message) implements AttestationCheckpointRule {
    @Override
    public List<String> check(AttestationCheckpoint item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
