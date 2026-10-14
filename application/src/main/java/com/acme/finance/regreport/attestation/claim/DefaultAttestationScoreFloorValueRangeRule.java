package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultAttestationScoreFloorValueRangeRule(
        double min,
        double max) implements DefaultAttestationScoreRule {
    @Override
    public List<String> check(DefaultAttestationScore item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
