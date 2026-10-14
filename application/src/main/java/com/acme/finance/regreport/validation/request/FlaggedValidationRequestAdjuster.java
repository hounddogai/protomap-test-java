package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.flags.Registry;

public record FlaggedValidationRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements ValidationRequestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ValidationRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
