package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionPlanAdjuster(double step) implements ProvisionPlanFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
