package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCashPositionRuleRules {
    private SeasonalCashPositionRuleRules() {}

    public static SeasonalCashPositionRuleValidator defaultSeasonalCashPositionRuleValidator() {
        return new SeasonalCashPositionRuleValidator(
                new ArrayList<>(List.of(
                        new SeasonalCashPositionRulePrincipalRangeRule(7.1, 4685.8),
                        new SeasonalCashPositionRuleScoreRangeRule(5.3, 2390.5),
                        new SeasonalCashPositionRuleAllowedCodeRule(new ArrayList<>(List.of("batched"))),
                        new SeasonalCashPositionRuleNameLengthRule(64),
                        new SeasonalCashPositionRuleCodePrefixRule("ACM"))));
    }
}
