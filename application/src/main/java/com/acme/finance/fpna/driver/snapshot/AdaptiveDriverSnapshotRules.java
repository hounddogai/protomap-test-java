package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDriverSnapshotRules {
    private AdaptiveDriverSnapshotRules() {}

    public static AdaptiveDriverSnapshotValidator defaultAdaptiveDriverSnapshotValidator() {
        return new AdaptiveDriverSnapshotValidator(
                new ArrayList<>(List.of(
                        new AdaptiveDriverSnapshotCeilingRangeRule(9.3, 4925.8),
                        new AdaptiveDriverSnapshotRequiredTitleRule("adaptive driver snapshot needs a value"),
                        new AdaptiveDriverSnapshotUpdatedAtRangeRule(1000, 3600))));
    }
}
