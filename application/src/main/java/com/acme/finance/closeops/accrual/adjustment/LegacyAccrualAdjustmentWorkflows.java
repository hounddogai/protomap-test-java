package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyAccrualAdjustmentWorkflows {
    private LegacyAccrualAdjustmentWorkflows() {}

    public static LegacyAccrualAdjustmentCoordinator newLegacyAccrualAdjustmentCoordinator(LegacyAccrualAdjustmentStore store, Clock clock) {
        return new LegacyAccrualAdjustmentCoordinator(
                store,
                LegacyAccrualAdjustmentRules.defaultLegacyAccrualAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
