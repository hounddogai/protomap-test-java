package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationOverrideCurrencyLengthRule(int maxLength) implements AttestationOverrideRule {
    @Override
    public List<String> check(AttestationOverride item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
