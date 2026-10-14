package com.acme.finance.investor.capitalcall.forecast;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCapitalCallVarianceRules {
    private LegacyCapitalCallVarianceRules() {}

    public static LegacyCapitalCallVarianceValidator defaultLegacyCapitalCallVarianceValidator() {
        return new LegacyCapitalCallVarianceValidator(
                new ArrayList<>(List.of(
                        new LegacyCapitalCallVarianceRequiredLabelRule("legacy capital call variance needs this field"),
                        new LegacyCapitalCallVarianceUnitLengthRule(64),
                        new LegacyCapitalCallVarianceRequiredUnitRule("legacy capital call variance needs a value"),
                        new LegacyCapitalCallVarianceAllowedLabelRule(new ArrayList<>(List.of("scheduled", "scheduled"))),
                        new LegacyCapitalCallVarianceCounterpartyLengthRule(120),
                        new LegacyCapitalCallVarianceRequiredCounterpartyRule("legacy capital call variance needs this field"))));
    }
}
