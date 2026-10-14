package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveProvisionCheckpointRules {
    private AdaptiveProvisionCheckpointRules() {}

    public static AdaptiveProvisionCheckpointValidator defaultAdaptiveProvisionCheckpointValidator() {
        return new AdaptiveProvisionCheckpointValidator(
                new ArrayList<>(List.of(
                        new AdaptiveProvisionCheckpointCostCenterLengthRule(80),
                        new AdaptiveProvisionCheckpointAmountRangeRule(2.3, 2977.2),
                        new AdaptiveProvisionCheckpointRequiredTitleRule("adaptive provision checkpoint needs a value"))));
    }
}
