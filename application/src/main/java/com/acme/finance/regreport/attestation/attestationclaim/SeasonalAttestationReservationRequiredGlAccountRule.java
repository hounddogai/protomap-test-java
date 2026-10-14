package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record SeasonalAttestationReservationRequiredGlAccountRule(
        String message) implements SeasonalAttestationReservationRule {
    @Override
    public List<String> check(SeasonalAttestationReservation item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
