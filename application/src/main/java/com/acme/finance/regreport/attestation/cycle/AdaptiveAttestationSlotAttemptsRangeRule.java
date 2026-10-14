package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationSlotAttemptsRangeRule(int min, int max) implements AdaptiveAttestationSlotRule {
    @Override
    public List<String> check(AdaptiveAttestationSlot item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
