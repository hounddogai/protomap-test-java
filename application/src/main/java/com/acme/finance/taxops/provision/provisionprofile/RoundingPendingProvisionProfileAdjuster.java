package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingProvisionProfileAdjuster(double step) implements PendingProvisionProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingProvisionProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
