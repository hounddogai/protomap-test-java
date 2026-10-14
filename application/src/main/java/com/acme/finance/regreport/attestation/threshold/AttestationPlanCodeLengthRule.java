package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationPlanCodeLengthRule(int maxLength) implements AttestationPlanRule {
    @Override
    public List<String> check(AttestationPlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
