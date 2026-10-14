package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record DefaultAttestationClaimCostCenterLengthRule(int maxLength) implements DefaultAttestationClaimRule {
    @Override
    public List<String> check(DefaultAttestationClaim item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
