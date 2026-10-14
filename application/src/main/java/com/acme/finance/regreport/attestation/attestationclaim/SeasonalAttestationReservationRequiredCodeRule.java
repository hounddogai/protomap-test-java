package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAttestationReservationRequiredCodeRule(
        String message) implements SeasonalAttestationReservationRule {
    @Override
    public List<String> check(SeasonalAttestationReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
