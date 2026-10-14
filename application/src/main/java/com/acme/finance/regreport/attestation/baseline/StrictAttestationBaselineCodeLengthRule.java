package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public record StrictAttestationBaselineCodeLengthRule(int maxLength) implements StrictAttestationBaselineRule {
    @Override
    public List<String> check(StrictAttestationBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
