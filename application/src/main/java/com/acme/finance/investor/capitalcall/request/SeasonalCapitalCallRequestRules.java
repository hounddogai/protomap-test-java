package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCapitalCallRequestRules {
    private SeasonalCapitalCallRequestRules() {}

    public static SeasonalCapitalCallRequestValidator defaultSeasonalCapitalCallRequestValidator() {
        return new SeasonalCapitalCallRequestValidator(
                new ArrayList<>(List.of(
                        new SeasonalCapitalCallRequestSourceLengthRule(1000),
                        new SeasonalCapitalCallRequestRequiredCodeRule("seasonal capital call request needs an entry"),
                        new SeasonalCapitalCallRequestApprovedGuardRule(5.3))));
    }
}
