package com.acme.finance.regreport.attestation.claim;

import java.util.ArrayList;
import java.util.List;

public record AttestationSegmentRequiredChannelRule(String message) implements AttestationSegmentRule {
    @Override
    public List<String> check(AttestationSegment item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
