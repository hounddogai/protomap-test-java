package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationAllocationRequiredSegmentRule(String message) implements AttestationAllocationRule {
    @Override
    public List<String> check(AttestationAllocation item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
