package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public final class NexusForecastRules {
    private NexusForecastRules() {}

    public static NexusForecastValidator defaultNexusForecastValidator() {
        return new NexusForecastValidator(
                new ArrayList<>(List.of(
                        new NexusForecastRateRangeRule(4.5, 2057.1),
                        new NexusForecastRevisionRangeRule(16, 255),
                        new NexusForecastAllowedPhoneRule(new ArrayList<>()),
                        new NexusForecastCodePrefixRule("OPS"),
                        new NexusForecastRequiredPhoneRule("nexus forecast needs this field"),
                        new NexusForecastRequiredCodeRule("nexus forecast needs this field"))));
    }
}
