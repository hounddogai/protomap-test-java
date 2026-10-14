package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackValidationSnapshotWorkflows {
    private FallbackValidationSnapshotWorkflows() {}

    public static FallbackValidationSnapshotCoordinator newFallbackValidationSnapshotCoordinator(FallbackValidationSnapshotStore store, Clock clock) {
        return new FallbackValidationSnapshotCoordinator(
                store,
                FallbackValidationSnapshotRules.defaultFallbackValidationSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
