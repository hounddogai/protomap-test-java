package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public record AttestationSlotRequiredNotesRule(String message) implements AttestationSlotRule {
    @Override
    public List<String> check(AttestationSlot item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
