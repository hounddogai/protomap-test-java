package com.acme.finance.regreport.attestation.tier;

import java.util.List;

public record TieredAttestationTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AttestationTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AttestationTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
