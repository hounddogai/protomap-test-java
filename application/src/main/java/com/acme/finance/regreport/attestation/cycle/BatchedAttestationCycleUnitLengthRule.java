package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationCycleUnitLengthRule(int maxLength) implements BatchedAttestationCycleRule {
    @Override
    public List<String> check(BatchedAttestationCycle item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
