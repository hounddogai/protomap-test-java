package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AllocationForecastRules {
    private AllocationForecastRules() {}

    public static AllocationForecastValidator defaultAllocationForecastValidator() {
        return new AllocationForecastValidator(
                new ArrayList<>(List.of(
                        new AllocationForecastAllowedCountryRule(new ArrayList<>()),
                        new AllocationForecastRequiredCountryRule("allocation forecast needs this field"),
                        new AllocationForecastNameLengthRule(86400),
                        new AllocationForecastBookingDateRangeRule(16, 80))));
    }
}
