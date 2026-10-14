package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public final class BillingForecastRules {
    private BillingForecastRules() {}

    public static BillingForecastValidator defaultBillingForecastValidator() {
        return new BillingForecastValidator(
                new ArrayList<>(List.of(
                        new BillingForecastBookingDateRangeRule(80, 1000),
                        new BillingForecastRequiredTitleRule("billing forecast needs a value"),
                        new BillingForecastRequiredSourceRule("billing forecast needs this field"),
                        new BillingForecastAllowedSourceRule(new ArrayList<>()))));
    }
}
