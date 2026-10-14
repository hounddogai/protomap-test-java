package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record ManualAttestationSegmentRequiredReviewerRule(String message) implements ManualAttestationSegmentRule {
    @Override
    public List<String> check(ManualAttestationSegment item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
