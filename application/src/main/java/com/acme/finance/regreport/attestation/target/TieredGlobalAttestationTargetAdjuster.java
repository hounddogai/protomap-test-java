package com.acme.finance.regreport.attestation.target;

import java.util.List;

public record TieredGlobalAttestationTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalAttestationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalAttestationTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
