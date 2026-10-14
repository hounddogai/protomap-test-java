package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;

public record TieredRegionalAttestationNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalAttestationNoticeStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalAttestationNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
