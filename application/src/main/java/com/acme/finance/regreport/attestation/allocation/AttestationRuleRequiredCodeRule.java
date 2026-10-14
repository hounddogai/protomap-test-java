package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationRuleRequiredCodeRule(String message) implements AttestationRuleRule {
    @Override
    public List<String> check(AttestationRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
