package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationVarianceRequiredLedgerCodeRule(String message) implements AttestationVarianceRule {
    @Override
    public List<String> check(AttestationVariance item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
