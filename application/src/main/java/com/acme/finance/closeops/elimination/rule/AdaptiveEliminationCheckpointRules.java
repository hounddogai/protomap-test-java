package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveEliminationCheckpointRules {
    private AdaptiveEliminationCheckpointRules() {}

    public static AdaptiveEliminationCheckpointValidator defaultAdaptiveEliminationCheckpointValidator() {
        return new AdaptiveEliminationCheckpointValidator(
                new ArrayList<>(List.of(
                        new AdaptiveEliminationCheckpointRequiredCodeRule("adaptive elimination checkpoint needs this field"),
                        new AdaptiveEliminationCheckpointRateRangeRule(1.8, 2847.7),
                        new AdaptiveEliminationCheckpointCodePrefixRule("OPS"),
                        new AdaptiveEliminationCheckpointOwnerIdLengthRule(1000),
                        new AdaptiveEliminationCheckpointAllowedOwnerIdRule(
                                new ArrayList<>(List.of("fallback", "weighted", "fallback"))))));
    }
}
