package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictAttestationRequestCodePrefixRule(String prefix) implements StrictAttestationRequestRule {
    @Override
    public List<String> check(StrictAttestationRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
