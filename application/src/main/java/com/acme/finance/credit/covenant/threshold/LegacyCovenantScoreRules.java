package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCovenantScoreRules {
    private LegacyCovenantScoreRules() {}

    public static LegacyCovenantScoreValidator defaultLegacyCovenantScoreValidator() {
        return new LegacyCovenantScoreValidator(
                new ArrayList<>(List.of(
                        new LegacyCovenantScorePriorityRangeRule(32, 1000),
                        new LegacyCovenantScoreTenorDaysRangeRule(16, 120),
                        new LegacyCovenantScoreRequiredNameRule("legacy covenant score needs an entry"))));
    }
}
