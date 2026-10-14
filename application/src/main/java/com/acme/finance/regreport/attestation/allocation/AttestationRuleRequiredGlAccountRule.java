package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationRuleRequiredGlAccountRule(String message) implements AttestationRuleRule {
    @Override
    public List<String> check(AttestationRule item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
