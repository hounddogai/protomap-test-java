package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record DefaultAttestationScoreCodeLengthRule(int maxLength) implements DefaultAttestationScoreRule {
    @Override
    public List<String> check(DefaultAttestationScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
