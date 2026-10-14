package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAttestationReservationFloorValueRangeRule(
        double min,
        double max) implements SeasonalAttestationReservationRule {
    @Override
    public List<String> check(SeasonalAttestationReservation item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
