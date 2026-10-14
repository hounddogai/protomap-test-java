package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedAttestationThresholdCodePrefixRule(String prefix) implements CappedAttestationThresholdRule {
    @Override
    public List<String> check(CappedAttestationThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
