package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCovenantForecastRules {
    private LegacyCovenantForecastRules() {}

    public static LegacyCovenantForecastValidator defaultLegacyCovenantForecastValidator() {
        return new LegacyCovenantForecastValidator(
                new ArrayList<>(List.of(
                        new LegacyCovenantForecastActiveGuardRule(5.9),
                        new LegacyCovenantForecastTitleLengthRule(86400),
                        new LegacyCovenantForecastAllowedCodeRule(new ArrayList<>(List.of("lenient", "regional", "batched"))))));
    }
}
