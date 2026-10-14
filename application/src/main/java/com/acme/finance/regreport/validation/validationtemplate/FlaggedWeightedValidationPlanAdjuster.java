package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedValidationPlanAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedValidationPlanFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedValidationPlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
