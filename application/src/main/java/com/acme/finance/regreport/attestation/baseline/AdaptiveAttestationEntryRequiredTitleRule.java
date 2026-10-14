package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationEntryRequiredTitleRule(String message) implements AdaptiveAttestationEntryRule {
    @Override
    public List<String> check(AdaptiveAttestationEntry item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
