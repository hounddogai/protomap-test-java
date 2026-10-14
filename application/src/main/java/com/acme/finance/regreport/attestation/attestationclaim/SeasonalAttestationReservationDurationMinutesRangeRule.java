package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAttestationReservationDurationMinutesRangeRule(
        int min,
        int max) implements SeasonalAttestationReservationRule {
    @Override
    public List<String> check(SeasonalAttestationReservation item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
