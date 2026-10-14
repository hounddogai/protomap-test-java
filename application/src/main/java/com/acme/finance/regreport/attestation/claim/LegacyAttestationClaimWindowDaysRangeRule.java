package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record LegacyAttestationClaimWindowDaysRangeRule(int min, int max) implements LegacyAttestationClaimRule {
    @Override
    public List<String> check(LegacyAttestationClaim item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
