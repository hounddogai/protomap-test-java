package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceScoreRules {
    private StandalonePriceScoreRules() {}

    public static StandalonePriceScoreValidator defaultStandalonePriceScoreValidator() {
        return new StandalonePriceScoreValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceScoreRequiredCodeRule("standalone price score needs an entry"),
                        new StandalonePriceScoreAllowedLocaleRule(new ArrayList<>(List.of("lenient", "manual", "scheduled"))),
                        new StandalonePriceScoreCodePrefixRule("ACM"),
                        new StandalonePriceScorePrincipalRangeRule(6.0, 2564.5),
                        new StandalonePriceScoreCodeLengthRule(86400),
                        new StandalonePriceScoreRequiredTitleRule("standalone price score needs a value"))));
    }
}
