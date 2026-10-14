package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveAttestationEntryCodePrefixRule(String prefix) implements AdaptiveAttestationEntryRule {
    @Override
    public List<String> check(AdaptiveAttestationEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
