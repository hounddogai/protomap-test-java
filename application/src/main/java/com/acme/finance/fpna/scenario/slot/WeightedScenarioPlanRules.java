package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public final class WeightedScenarioPlanRules {
    private WeightedScenarioPlanRules() {}

    public static WeightedScenarioPlanValidator defaultWeightedScenarioPlanValidator() {
        return new WeightedScenarioPlanValidator(
                new ArrayList<>(List.of(
                        new WeightedScenarioPlanAllowedOwnerIdRule(new ArrayList<>()),
                        new WeightedScenarioPlanRequiredContactEmailRule("weighted scenario plan needs an entry"),
                        new WeightedScenarioPlanRequiredTitleRule("weighted scenario plan needs this field"))));
    }
}
