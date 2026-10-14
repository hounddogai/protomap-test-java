package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalAmortizationProfileAdjuster(double step) implements RegionalAmortizationProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalAmortizationProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
