package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualAmortizationBundleAdjuster(double step) implements ManualAmortizationBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualAmortizationBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
