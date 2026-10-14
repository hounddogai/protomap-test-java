package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public record AttestationLedgerRequiredCodeRule(String message) implements AttestationLedgerRule {
    @Override
    public List<String> check(AttestationLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
