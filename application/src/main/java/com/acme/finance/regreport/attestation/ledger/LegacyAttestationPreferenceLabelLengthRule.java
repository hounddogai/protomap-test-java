package com.acme.finance.regreport.attestation.ledger;

import java.util.ArrayList;
import java.util.List;

public record LegacyAttestationPreferenceLabelLengthRule(int maxLength) implements LegacyAttestationPreferenceRule {
    @Override
    public List<String> check(LegacyAttestationPreference item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
