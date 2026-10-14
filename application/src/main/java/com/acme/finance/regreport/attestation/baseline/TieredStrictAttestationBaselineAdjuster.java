package com.acme.finance.regreport.attestation.baseline;

import java.util.List;

public record TieredStrictAttestationBaselineAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictAttestationBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictAttestationBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
