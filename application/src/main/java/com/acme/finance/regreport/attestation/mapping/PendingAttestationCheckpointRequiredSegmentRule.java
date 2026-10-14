package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public record PendingAttestationCheckpointRequiredSegmentRule(
        String message) implements PendingAttestationCheckpointRule {
    @Override
    public List<String> check(PendingAttestationCheckpoint item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
