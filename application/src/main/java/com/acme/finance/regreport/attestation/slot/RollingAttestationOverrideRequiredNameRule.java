package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingAttestationOverrideRequiredNameRule(String message) implements RollingAttestationOverrideRule {
    @Override
    public List<String> check(RollingAttestationOverride item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
