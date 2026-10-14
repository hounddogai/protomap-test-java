package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public record AttestationAllocationRegionLengthRule(int maxLength) implements AttestationAllocationRule {
    @Override
    public List<String> check(AttestationAllocation item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
