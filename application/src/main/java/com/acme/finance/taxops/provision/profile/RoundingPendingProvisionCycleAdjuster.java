package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingProvisionCycleAdjuster(double step) implements PendingProvisionCycleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingProvisionCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
