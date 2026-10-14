package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationDigestGraceDaysRangeRule(int min, int max) implements AdaptiveAttestationDigestRule {
    @Override
    public List<String> check(AdaptiveAttestationDigest item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
