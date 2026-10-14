package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationAllocationAdjuster(double step) implements ValidationAllocationFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
