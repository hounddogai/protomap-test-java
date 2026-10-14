package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientProvisionCycleAdjuster(double step) implements LenientProvisionCycleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientProvisionCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
