package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record AttestationAdjustmentRequiredReviewerRule(String message) implements AttestationAdjustmentRule {
    @Override
    public List<String> check(AttestationAdjustment item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
