package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultContractBundleAdjuster(double step) implements DefaultContractBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultContractBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
