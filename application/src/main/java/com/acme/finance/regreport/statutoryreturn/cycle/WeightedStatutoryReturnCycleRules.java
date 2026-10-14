package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public final class WeightedStatutoryReturnCycleRules {
    private WeightedStatutoryReturnCycleRules() {}

    public static WeightedStatutoryReturnCycleValidator defaultWeightedStatutoryReturnCycleValidator() {
        return new WeightedStatutoryReturnCycleValidator(
                new ArrayList<>(List.of(
                        new WeightedStatutoryReturnCycleVersionRangeRule(64, 3600),
                        new WeightedStatutoryReturnCycleAllowedCodeRule(new ArrayList<>()),
                        new WeightedStatutoryReturnCycleRequiredLabelRule("weighted statutory return cycle needs an entry"),
                        new WeightedStatutoryReturnCycleCodeLengthRule(3600),
                        new WeightedStatutoryReturnCycleAttemptsRangeRule(16, 16),
                        new WeightedStatutoryReturnCycleLabelLengthRule(1000))));
    }
}
