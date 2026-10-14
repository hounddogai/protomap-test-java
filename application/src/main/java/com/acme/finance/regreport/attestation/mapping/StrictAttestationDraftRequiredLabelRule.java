package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationDraftRequiredLabelRule(String message) implements StrictAttestationDraftRule {
    @Override
    public List<String> check(StrictAttestationDraft item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
