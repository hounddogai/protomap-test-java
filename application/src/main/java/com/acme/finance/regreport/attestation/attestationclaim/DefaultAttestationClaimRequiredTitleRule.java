package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record DefaultAttestationClaimRequiredTitleRule(String message) implements DefaultAttestationClaimRule {
    @Override
    public List<String> check(DefaultAttestationClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
