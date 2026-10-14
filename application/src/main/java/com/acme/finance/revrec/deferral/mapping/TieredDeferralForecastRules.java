package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public final class TieredDeferralForecastRules {
    private TieredDeferralForecastRules() {}

    public static TieredDeferralForecastValidator defaultTieredDeferralForecastValidator() {
        return new TieredDeferralForecastValidator(
                new ArrayList<>(List.of(
                        new TieredDeferralForecastRequiredLabelRule("tiered deferral forecast needs this field"),
                        new TieredDeferralForecastRequiredCodeRule("tiered deferral forecast needs a value"),
                        new TieredDeferralForecastCodePrefixRule("OPS"),
                        new TieredDeferralForecastRequiredPhoneRule("tiered deferral forecast needs a value"),
                        new TieredDeferralForecastAllowedOwnerIdRule(new ArrayList<>(List.of("manual", "capped"))))));
    }
}
