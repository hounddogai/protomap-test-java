package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AttestationCheckpointCodePrefixRule(String prefix) implements AttestationCheckpointRule {
    @Override
    public List<String> check(AttestationCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
