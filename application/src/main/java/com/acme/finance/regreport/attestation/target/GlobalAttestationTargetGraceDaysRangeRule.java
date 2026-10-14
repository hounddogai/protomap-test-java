package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record GlobalAttestationTargetGraceDaysRangeRule(int min, int max) implements GlobalAttestationTargetRule {
    @Override
    public List<String> check(GlobalAttestationTarget item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
