package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationDigestLimitRangeRule(int min, int max) implements AdaptiveAttestationDigestRule {
    @Override
    public List<String> check(AdaptiveAttestationDigest item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
