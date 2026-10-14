package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCapitalCallTemplateRules {
    private SeasonalCapitalCallTemplateRules() {}

    public static SeasonalCapitalCallTemplateValidator defaultSeasonalCapitalCallTemplateValidator() {
        return new SeasonalCapitalCallTemplateValidator(
                new ArrayList<>(List.of(
                        new SeasonalCapitalCallTemplateCountryLengthRule(64),
                        new SeasonalCapitalCallTemplatePinnedGuardRule(0.1),
                        new SeasonalCapitalCallTemplateGlAccountLengthRule(255))));
    }
}
