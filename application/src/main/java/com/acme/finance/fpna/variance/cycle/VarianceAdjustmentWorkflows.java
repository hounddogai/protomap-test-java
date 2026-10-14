package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VarianceAdjustmentWorkflows {
    private VarianceAdjustmentWorkflows() {}

    public static VarianceAdjustmentCoordinator newVarianceAdjustmentCoordinator(VarianceAdjustmentStore store, Clock clock, Registry flags) {
        return new VarianceAdjustmentCoordinator(
                store,
                VarianceAdjustmentRules.defaultVarianceAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                VarianceAdjustmentEngines.defaultVarianceAdjustmentEngine(flags));
    }
}
