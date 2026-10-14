package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PendingHeadcountPlanCheckpointRules {
    private PendingHeadcountPlanCheckpointRules() {}

    public static PendingHeadcountPlanCheckpointValidator defaultPendingHeadcountPlanCheckpointValidator() {
        return new PendingHeadcountPlanCheckpointValidator(
                new ArrayList<>(List.of(
                        new PendingHeadcountPlanCheckpointRequiredLocaleRule("pending headcount plan checkpoint needs a value"),
                        new PendingHeadcountPlanCheckpointLocaleLengthRule(16),
                        new PendingHeadcountPlanCheckpointAllowedTitleRule(
                                new ArrayList<>(List.of("capped", "scheduled", "adaptive"))))));
    }
}
