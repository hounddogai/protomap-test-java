package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionExceptionAdjuster(double step) implements ProvisionExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
