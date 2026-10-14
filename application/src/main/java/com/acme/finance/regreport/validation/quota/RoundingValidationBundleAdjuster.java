package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationBundleAdjuster(double step) implements ValidationBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
