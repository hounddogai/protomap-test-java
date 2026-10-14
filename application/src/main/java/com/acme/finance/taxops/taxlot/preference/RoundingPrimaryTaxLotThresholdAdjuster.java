package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryTaxLotThresholdAdjuster(double step) implements PrimaryTaxLotThresholdStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryTaxLotThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
