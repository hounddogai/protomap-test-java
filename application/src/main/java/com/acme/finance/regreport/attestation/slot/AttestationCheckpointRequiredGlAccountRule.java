package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record AttestationCheckpointRequiredGlAccountRule(String message) implements AttestationCheckpointRule {
    @Override
    public List<String> check(AttestationCheckpoint item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
