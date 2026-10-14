package com.acme.finance.regreport.attestation.ledger;

import java.util.ArrayList;
import java.util.List;

public record LegacyAttestationPreferenceRequiredCostCenterRule(
        String message) implements LegacyAttestationPreferenceRule {
    @Override
    public List<String> check(LegacyAttestationPreference item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
