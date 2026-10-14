package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionMappingAdjuster(double step) implements ProvisionMappingFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
