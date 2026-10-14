package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScheduledValidationMappingAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScheduledValidationMappingModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScheduledValidationMapping item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
