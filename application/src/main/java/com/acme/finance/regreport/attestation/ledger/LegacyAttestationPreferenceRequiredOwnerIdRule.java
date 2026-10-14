package com.acme.finance.regreport.attestation.ledger;

import java.util.ArrayList;
import java.util.List;

public record LegacyAttestationPreferenceRequiredOwnerIdRule(
        String message) implements LegacyAttestationPreferenceRule {
    @Override
    public List<String> check(LegacyAttestationPreference item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
