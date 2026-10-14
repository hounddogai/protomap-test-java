package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationRuleRequiredTimezoneRule(String message) implements AttestationRuleRule {
    @Override
    public List<String> check(AttestationRule item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
