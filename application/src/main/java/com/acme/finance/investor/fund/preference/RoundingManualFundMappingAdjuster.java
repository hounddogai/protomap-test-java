package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualFundMappingAdjuster(double step) implements ManualFundMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualFundMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
