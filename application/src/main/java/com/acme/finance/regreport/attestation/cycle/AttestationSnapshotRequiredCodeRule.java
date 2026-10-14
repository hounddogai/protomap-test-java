package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record AttestationSnapshotRequiredCodeRule(String message) implements AttestationSnapshotRule {
    @Override
    public List<String> check(AttestationSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
