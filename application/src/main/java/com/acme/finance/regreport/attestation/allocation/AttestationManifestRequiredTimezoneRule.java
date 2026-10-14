package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationManifestRequiredTimezoneRule(String message) implements AttestationManifestRule {
    @Override
    public List<String> check(AttestationManifest item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
