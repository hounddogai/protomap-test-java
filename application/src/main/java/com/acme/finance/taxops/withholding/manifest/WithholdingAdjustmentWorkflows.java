package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingAdjustmentWorkflows {
    private WithholdingAdjustmentWorkflows() {}

    public static WithholdingAdjustmentCoordinator newWithholdingAdjustmentCoordinator(WithholdingAdjustmentStore store, Clock clock) {
        return new WithholdingAdjustmentCoordinator(
                store,
                WithholdingAdjustmentRules.defaultWithholdingAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
