package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public record PendingAttestationCheckpointCodeLengthRule(int maxLength) implements PendingAttestationCheckpointRule {
    @Override
    public List<String> check(PendingAttestationCheckpoint item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
