package com.acme.finance.revrec.deferral.estimate;

import java.util.ArrayList;
import java.util.List;

public final class DeferralForecastRules {
    private DeferralForecastRules() {}

    public static DeferralForecastValidator defaultDeferralForecastValidator() {
        return new DeferralForecastValidator(
                new ArrayList<>(List.of(
                        new DeferralForecastRequiredLabelRule("deferral forecast needs this field"),
                        new DeferralForecastRequiredCodeRule("deferral forecast needs this field"),
                        new DeferralForecastAllowedCountryRule(new ArrayList<>(List.of("default", "primary"))),
                        new DeferralForecastQuantityRangeRule(80, 255))));
    }
}
