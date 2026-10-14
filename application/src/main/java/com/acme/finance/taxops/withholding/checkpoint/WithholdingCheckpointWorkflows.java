package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingCheckpointWorkflows {
    private WithholdingCheckpointWorkflows() {}

    public static WithholdingCheckpointCoordinator newWithholdingCheckpointCoordinator(WithholdingCheckpointStore store, Clock clock) {
        return new WithholdingCheckpointCoordinator(
                store,
                WithholdingCheckpointRules.defaultWithholdingCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
