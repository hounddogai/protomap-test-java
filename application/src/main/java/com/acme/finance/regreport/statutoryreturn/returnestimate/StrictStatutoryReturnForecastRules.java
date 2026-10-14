package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public final class StrictStatutoryReturnForecastRules {
    private StrictStatutoryReturnForecastRules() {}

    public static StrictStatutoryReturnForecastValidator defaultStrictStatutoryReturnForecastValidator() {
        return new StrictStatutoryReturnForecastValidator(
                new ArrayList<>(List.of(
                        new StrictStatutoryReturnForecastDiscountRangeRule(7.6, 1229.1),
                        new StrictStatutoryReturnForecastCostCenterLengthRule(80),
                        new StrictStatutoryReturnForecastTitleLengthRule(1000),
                        new StrictStatutoryReturnForecastCodePrefixRule("X"))));
    }
}
