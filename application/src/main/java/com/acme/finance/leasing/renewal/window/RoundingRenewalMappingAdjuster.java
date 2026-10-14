package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalMappingAdjuster(double step) implements RenewalMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
