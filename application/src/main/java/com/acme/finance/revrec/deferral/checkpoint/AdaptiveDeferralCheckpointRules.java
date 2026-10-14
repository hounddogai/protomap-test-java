package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDeferralCheckpointRules {
    private AdaptiveDeferralCheckpointRules() {}

    public static AdaptiveDeferralCheckpointValidator defaultAdaptiveDeferralCheckpointValidator() {
        return new AdaptiveDeferralCheckpointValidator(
                new ArrayList<>(List.of(
                        new AdaptiveDeferralCheckpointRequiredSummaryRule("adaptive deferral checkpoint needs a value"),
                        new AdaptiveDeferralCheckpointRequiredSourceRule("adaptive deferral checkpoint needs an entry"),
                        new AdaptiveDeferralCheckpointSourceLengthRule(120),
                        new AdaptiveDeferralCheckpointSummaryLengthRule(80),
                        new AdaptiveDeferralCheckpointRequiredCodeRule("adaptive deferral checkpoint needs a value"),
                        new AdaptiveDeferralCheckpointThresholdRangeRule(2.9, 4198.7))));
    }
}
