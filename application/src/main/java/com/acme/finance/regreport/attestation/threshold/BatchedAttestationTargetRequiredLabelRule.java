package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationTargetRequiredLabelRule(String message) implements BatchedAttestationTargetRule {
    @Override
    public List<String> check(BatchedAttestationTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
