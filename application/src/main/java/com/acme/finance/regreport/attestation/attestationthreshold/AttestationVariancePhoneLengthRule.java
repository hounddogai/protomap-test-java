package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationVariancePhoneLengthRule(int maxLength) implements AttestationVarianceRule {
    @Override
    public List<String> check(AttestationVariance item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
