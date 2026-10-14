package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record AttestationProfileRequiredTitleRule(String message) implements AttestationProfileRule {
    @Override
    public List<String> check(AttestationProfile item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
