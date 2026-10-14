package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveScheduleForecastRules {
    private AdaptiveScheduleForecastRules() {}

    public static AdaptiveScheduleForecastValidator defaultAdaptiveScheduleForecastValidator() {
        return new AdaptiveScheduleForecastValidator(
                new ArrayList<>(List.of(
                        new AdaptiveScheduleForecastFloorValueRangeRule(7.2, 4656.8),
                        new AdaptiveScheduleForecastInvoiceRefLengthRule(255),
                        new AdaptiveScheduleForecastRequiredInvoiceRefRule("adaptive schedule forecast needs a value"))));
    }
}
