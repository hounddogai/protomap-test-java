package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationRequestRequiredLabelRule(String message) implements StrictAttestationRequestRule {
    @Override
    public List<String> check(StrictAttestationRequest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
