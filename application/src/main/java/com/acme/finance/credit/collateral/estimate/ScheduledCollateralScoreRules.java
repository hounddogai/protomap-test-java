package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCollateralScoreRules {
    private ScheduledCollateralScoreRules() {}

    public static ScheduledCollateralScoreValidator defaultScheduledCollateralScoreValidator() {
        return new ScheduledCollateralScoreValidator(
                new ArrayList<>(List.of(
                        new ScheduledCollateralScoreAllowedTitleRule(new ArrayList<>(List.of("global", "scheduled", "default"))),
                        new ScheduledCollateralScoreRequiredTitleRule("scheduled collateral score needs a value"),
                        new ScheduledCollateralScoreCodePrefixRule("Q"),
                        new ScheduledCollateralScoreCodeLengthRule(32),
                        new ScheduledCollateralScoreUnitLengthRule(80),
                        new ScheduledCollateralScoreCategoryLengthRule(64))));
    }
}
