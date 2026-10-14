package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalEliminationRuleRules {
    private SeasonalEliminationRuleRules() {}

    public static SeasonalEliminationRuleValidator defaultSeasonalEliminationRuleValidator() {
        return new SeasonalEliminationRuleValidator(
                new ArrayList<>(List.of(
                        new SeasonalEliminationRuleAllowedFiscalPeriodRule(new ArrayList<>()),
                        new SeasonalEliminationRuleFiscalPeriodLengthRule(1000),
                        new SeasonalEliminationRuleRequiredTitleRule("seasonal elimination rule needs an entry"),
                        new SeasonalEliminationRuleRequiredLabelRule("seasonal elimination rule needs a value"),
                        new SeasonalEliminationRuleInterestRateRangeRule(3.7, 1697.8))));
    }
}
