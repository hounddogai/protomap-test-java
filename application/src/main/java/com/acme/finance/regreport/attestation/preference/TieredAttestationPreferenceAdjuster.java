package com.acme.finance.regreport.attestation.preference;

import java.util.List;

public record TieredAttestationPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AttestationPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
