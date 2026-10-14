package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public final class FilingScoreRules {
    private FilingScoreRules() {}

    public static FilingScoreValidator defaultFilingScoreValidator() {
        return new FilingScoreValidator(
                new ArrayList<>(List.of(
                        new FilingScoreRequiredTitleRule("filing score needs this field"),
                        new FilingScoreGraceDaysRangeRule(1000, 86400),
                        new FilingScoreAllowedCodeRule(new ArrayList<>(List.of("strict", "primary"))),
                        new FilingScoreFiscalPeriodLengthRule(1000))));
    }
}
