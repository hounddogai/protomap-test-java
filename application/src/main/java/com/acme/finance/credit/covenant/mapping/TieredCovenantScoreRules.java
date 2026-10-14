package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public final class TieredCovenantScoreRules {
    private TieredCovenantScoreRules() {}

    public static TieredCovenantScoreValidator defaultTieredCovenantScoreValidator() {
        return new TieredCovenantScoreValidator(
                new ArrayList<>(List.of(
                        new TieredCovenantScoreRequiredGlAccountRule("tiered covenant score needs an entry"),
                        new TieredCovenantScoreGlAccountLengthRule(80),
                        new TieredCovenantScoreFxRateRangeRule(7.3, 2935.7),
                        new TieredCovenantScoreRequiredNameRule("tiered covenant score needs an entry"),
                        new TieredCovenantScorePrincipalRangeRule(8.3, 3160.2))));
    }
}
