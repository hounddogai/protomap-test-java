package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record ManualAttestationSegmentReviewerLengthRule(int maxLength) implements ManualAttestationSegmentRule {
    @Override
    public List<String> check(ManualAttestationSegment item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
