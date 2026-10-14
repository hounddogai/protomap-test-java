package com.acme.finance.regreport.attestation.window;

import java.util.ArrayList;
import java.util.List;

public record AttestationPolicyCostCenterLengthRule(int maxLength) implements AttestationPolicyRule {
    @Override
    public List<String> check(AttestationPolicy item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
