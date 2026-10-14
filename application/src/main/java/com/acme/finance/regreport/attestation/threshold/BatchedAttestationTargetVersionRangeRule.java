package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationTargetVersionRangeRule(int min, int max) implements BatchedAttestationTargetRule {
    @Override
    public List<String> check(BatchedAttestationTarget item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
