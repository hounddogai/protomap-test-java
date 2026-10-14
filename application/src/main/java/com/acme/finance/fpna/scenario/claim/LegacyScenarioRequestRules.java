package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public final class LegacyScenarioRequestRules {
    private LegacyScenarioRequestRules() {}

    public static LegacyScenarioRequestValidator defaultLegacyScenarioRequestValidator() {
        return new LegacyScenarioRequestValidator(
                new ArrayList<>(List.of(
                        new LegacyScenarioRequestRequiredCodeRule("legacy scenario request needs an entry"),
                        new LegacyScenarioRequestRequiredContactEmailRule("legacy scenario request needs this field"),
                        new LegacyScenarioRequestCodeLengthRule(255),
                        new LegacyScenarioRequestUnitLengthRule(64),
                        new LegacyScenarioRequestAllowedLocaleRule(new ArrayList<>(List.of("legacy"))),
                        new LegacyScenarioRequestMarginRangeRule(5.9, 4973.0))));
    }
}
