package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingValidationPolicyAdjuster(double step) implements RollingValidationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingValidationPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
