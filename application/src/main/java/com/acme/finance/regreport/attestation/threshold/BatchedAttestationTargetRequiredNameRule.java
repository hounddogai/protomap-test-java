package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationTargetRequiredNameRule(String message) implements BatchedAttestationTargetRule {
    @Override
    public List<String> check(BatchedAttestationTarget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
