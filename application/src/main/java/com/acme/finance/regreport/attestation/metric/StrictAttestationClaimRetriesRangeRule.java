package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationClaimRetriesRangeRule(int min, int max) implements StrictAttestationClaimRule {
    @Override
    public List<String> check(StrictAttestationClaim item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
