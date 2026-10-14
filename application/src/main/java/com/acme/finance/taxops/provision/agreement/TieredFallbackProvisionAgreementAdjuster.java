package com.acme.finance.taxops.provision.agreement;

import java.util.List;

public record TieredFallbackProvisionAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackProvisionAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackProvisionAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
