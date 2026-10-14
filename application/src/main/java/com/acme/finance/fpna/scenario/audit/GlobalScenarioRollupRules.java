package com.acme.finance.fpna.scenario.audit;

import java.util.ArrayList;
import java.util.List;

public final class GlobalScenarioRollupRules {
    private GlobalScenarioRollupRules() {}

    public static GlobalScenarioRollupValidator defaultGlobalScenarioRollupValidator() {
        return new GlobalScenarioRollupValidator(
                new ArrayList<>(List.of(
                        new GlobalScenarioRollupRequiredUnitRule("global scenario rollup needs this field"),
                        new GlobalScenarioRollupPhoneLengthRule(120),
                        new GlobalScenarioRollupUnitLengthRule(1000))));
    }
}
