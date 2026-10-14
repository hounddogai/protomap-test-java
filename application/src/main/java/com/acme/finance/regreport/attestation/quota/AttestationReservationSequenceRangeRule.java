package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record AttestationReservationSequenceRangeRule(int min, int max) implements AttestationReservationRule {
    @Override
    public List<String> check(AttestationReservation item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
