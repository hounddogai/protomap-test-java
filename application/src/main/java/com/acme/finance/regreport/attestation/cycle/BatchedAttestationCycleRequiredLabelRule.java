package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationCycleRequiredLabelRule(String message) implements BatchedAttestationCycleRule {
    @Override
    public List<String> check(BatchedAttestationCycle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
