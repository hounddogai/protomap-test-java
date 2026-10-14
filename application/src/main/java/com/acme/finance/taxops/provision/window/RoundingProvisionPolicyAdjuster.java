package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingProvisionPolicyAdjuster(double step) implements ProvisionPolicyStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ProvisionPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
