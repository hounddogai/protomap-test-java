package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public final class FilingScoreRules {
    private FilingScoreRules() {}

    public static FilingScoreValidator defaultFilingScoreValidator() {
        return new FilingScoreValidator(
                new ArrayList<>(List.of(
                        new FilingScoreRequiredNotesRule("filing score needs a value"),
                        new FilingScoreRequiredEntityCodeRule("filing score needs a value"),
                        new FilingScoreQuantityRangeRule(32, 80))));
    }
}
