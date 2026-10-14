package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationOverrideCapacityRangeRule(int min, int max) implements AttestationOverrideRule {
    @Override
    public List<String> check(AttestationOverride item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
