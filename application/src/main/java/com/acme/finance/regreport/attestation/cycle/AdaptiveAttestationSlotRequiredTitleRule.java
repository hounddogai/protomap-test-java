package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationSlotRequiredTitleRule(String message) implements AdaptiveAttestationSlotRule {
    @Override
    public List<String> check(AdaptiveAttestationSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
