package com.acme.finance.regreport.attestation.quota;

import java.util.Map;

public record TitleAttestationReservationAdjuster(Map<String, Double> factors) implements AttestationReservationStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AttestationReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
