package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationEntryRequiredCodeRule(String message) implements AdaptiveAttestationEntryRule {
    @Override
    public List<String> check(AdaptiveAttestationEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
