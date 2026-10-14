package com.acme.finance.regreport.attestation.cycle;

import java.util.List;

public record TieredPrimaryAttestationTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryAttestationTargetModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryAttestationTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
