package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationBaselineRequiredLedgerCodeRule(String message) implements AttestationBaselineRule {
    @Override
    public List<String> check(AttestationBaseline item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
