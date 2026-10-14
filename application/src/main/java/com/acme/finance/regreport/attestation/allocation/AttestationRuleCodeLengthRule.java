package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationRuleCodeLengthRule(int maxLength) implements AttestationRuleRule {
    @Override
    public List<String> check(AttestationRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
