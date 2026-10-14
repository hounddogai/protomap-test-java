package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalAllocationExceptionRules {
    private SeasonalAllocationExceptionRules() {}

    public static SeasonalAllocationExceptionValidator defaultSeasonalAllocationExceptionValidator() {
        return new SeasonalAllocationExceptionValidator(
                new ArrayList<>(List.of(
                        new SeasonalAllocationExceptionRequiredCodeRule("seasonal allocation exception needs a value"),
                        new SeasonalAllocationExceptionAllowedNameRule(new ArrayList<>()),
                        new SeasonalAllocationExceptionRequiredNameRule("seasonal allocation exception needs an entry"),
                        new SeasonalAllocationExceptionRequiredGlAccountRule("seasonal allocation exception needs a value"),
                        new SeasonalAllocationExceptionCountryLengthRule(86400))));
    }
}
