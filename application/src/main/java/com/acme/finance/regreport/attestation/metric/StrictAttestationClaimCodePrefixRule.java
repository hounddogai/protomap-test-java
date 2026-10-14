package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictAttestationClaimCodePrefixRule(String prefix) implements StrictAttestationClaimRule {
    @Override
    public List<String> check(StrictAttestationClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
