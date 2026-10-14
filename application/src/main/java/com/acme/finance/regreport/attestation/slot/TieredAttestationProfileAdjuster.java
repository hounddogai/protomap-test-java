package com.acme.finance.regreport.attestation.slot;

import java.util.List;

public record TieredAttestationProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AttestationProfileModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AttestationProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
