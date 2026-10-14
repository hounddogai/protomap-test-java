package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedValidationTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedValidationTemplateStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedValidationTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
