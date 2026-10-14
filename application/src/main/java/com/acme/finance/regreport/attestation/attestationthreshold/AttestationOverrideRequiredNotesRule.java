package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationOverrideRequiredNotesRule(String message) implements AttestationOverrideRule {
    @Override
    public List<String> check(AttestationOverride item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
