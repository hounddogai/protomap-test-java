package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public record AttestationGroupRequiredLabelRule(String message) implements AttestationGroupRule {
    @Override
    public List<String> check(AttestationGroup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
