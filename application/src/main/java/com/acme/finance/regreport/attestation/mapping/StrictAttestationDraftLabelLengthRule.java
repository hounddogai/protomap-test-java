package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationDraftLabelLengthRule(int maxLength) implements StrictAttestationDraftRule {
    @Override
    public List<String> check(StrictAttestationDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
