package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePeriodCloseScoreRules {
    private AdaptivePeriodCloseScoreRules() {}

    public static AdaptivePeriodCloseScoreValidator defaultAdaptivePeriodCloseScoreValidator() {
        return new AdaptivePeriodCloseScoreValidator(
                new ArrayList<>(List.of(
                        new AdaptivePeriodCloseScoreFiscalPeriodLengthRule(120),
                        new AdaptivePeriodCloseScoreNameLengthRule(80),
                        new AdaptivePeriodCloseScoreAllowedCodeRule(new ArrayList<>(List.of("regional"))),
                        new AdaptivePeriodCloseScoreRatioRangeRule(9.0, 1450.2),
                        new AdaptivePeriodCloseScoreRequiredNameRule("adaptive period close score needs a value"))));
    }
}
