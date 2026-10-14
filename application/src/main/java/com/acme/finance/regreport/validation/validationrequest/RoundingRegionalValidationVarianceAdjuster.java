package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalValidationVarianceAdjuster(double step) implements RegionalValidationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalValidationVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
