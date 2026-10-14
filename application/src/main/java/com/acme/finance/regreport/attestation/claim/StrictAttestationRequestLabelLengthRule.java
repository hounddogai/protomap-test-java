package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationRequestLabelLengthRule(int maxLength) implements StrictAttestationRequestRule {
    @Override
    public List<String> check(StrictAttestationRequest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
