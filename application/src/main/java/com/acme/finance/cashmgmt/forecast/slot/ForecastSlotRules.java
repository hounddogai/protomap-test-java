package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public final class ForecastSlotRules {
    private ForecastSlotRules() {}

    public static ForecastSlotValidator defaultForecastSlotValidator() {
        return new ForecastSlotValidator(
                new ArrayList<>(List.of(
                        new ForecastSlotLabelLengthRule(255),
                        new ForecastSlotRequiredChecksumRule("forecast slot needs this field"),
                        new ForecastSlotRequiredFiscalPeriodRule("forecast slot needs a value"),
                        new ForecastSlotRequiredCodeRule("forecast slot needs this field"),
                        new ForecastSlotAllowedFiscalPeriodRule(new ArrayList<>(List.of("scheduled"))))));
    }
}
