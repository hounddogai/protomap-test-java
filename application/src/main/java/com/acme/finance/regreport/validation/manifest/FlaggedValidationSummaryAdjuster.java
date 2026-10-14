package com.acme.finance.regreport.validation.manifest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedValidationSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements ValidationSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ValidationSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
