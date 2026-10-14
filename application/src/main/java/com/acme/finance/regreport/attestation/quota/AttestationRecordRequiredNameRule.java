package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record AttestationRecordRequiredNameRule(String message) implements AttestationRecordRule {
    @Override
    public List<String> check(AttestationRecord item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
