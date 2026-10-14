package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationBaselineNameLengthRule(int maxLength) implements StrictAttestationBaselineRule {
    @Override
    public List<String> check(StrictAttestationBaseline item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
