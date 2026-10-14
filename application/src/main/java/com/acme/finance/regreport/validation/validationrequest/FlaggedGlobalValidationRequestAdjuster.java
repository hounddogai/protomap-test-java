package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalValidationRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalValidationRequestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalValidationRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
