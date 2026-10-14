package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingAttestationOverrideNameLengthRule(int maxLength) implements RollingAttestationOverrideRule {
    @Override
    public List<String> check(RollingAttestationOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
