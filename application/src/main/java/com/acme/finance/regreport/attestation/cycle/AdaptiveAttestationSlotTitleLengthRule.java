package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationSlotTitleLengthRule(int maxLength) implements AdaptiveAttestationSlotRule {
    @Override
    public List<String> check(AdaptiveAttestationSlot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
